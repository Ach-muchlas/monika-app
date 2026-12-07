package com.sss.monikaapps.feature.update_customer.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import com.sss.monikaapps.R
import com.sss.monikaapps.common.component.CustomLoadingDialog
import com.sss.monikaapps.common.component.CustomTopBar
import com.sss.monikaapps.common.component.PhotoPickerBottomSheet
import com.sss.monikaapps.common.constanta.HomeFeatureConstant.FEATURE_UPDATE_DATA
import com.sss.monikaapps.common.data.SnackbarType
import com.sss.monikaapps.common.data.StatusNetwork
import com.sss.monikaapps.common.formatter.FormatterDate
import com.sss.monikaapps.common.helper.MapsHelper.openGoogleMaps
import com.sss.monikaapps.common.helper.rememberPhotoPickerWithCompress
import com.sss.monikaapps.common.model.SnackbarData
import com.sss.monikaapps.common.snackbar.SnackbarManager
import com.sss.monikaapps.common.theme.BackgroundLayout
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.common.viewmodel.LocationViewModel
import com.sss.monikaapps.common.viewmodel.PhotoViewModel
import com.sss.monikaapps.feature.update_customer.presentation.component.CardDetailCustomerForUpdate
import com.sss.monikaapps.feature.update_customer.presentation.component.CardDetailOwner
import com.sss.monikaapps.feature.update_customer.presentation.component.CardInfoSalesLocation
import kotlinx.coroutines.flow.MutableStateFlow
import org.koin.androidx.compose.koinViewModel

private enum class ActivePhotoTarget { KTP, NPWP }

@Composable
fun UpdateCustomerScreen(
    idVisit: String,
    onBackClick: () -> Unit,
    viewModel: UpdateCustomerViewModel = koinViewModel(),
    photoViewModel: PhotoViewModel = koinViewModel(),
    locationViewModel: LocationViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val formState = viewModel.formState

    // 1. Load Visit Detail & Ambil Lokasi GPS saat pertama kali masuk
    LaunchedEffect(idVisit) {
        if (idVisit.isNotEmpty()) {
            viewModel.fetchVisitDetail(idVisit)
        }
        locationViewModel.fetchLocation()
    }

    // 2. Observe Data Visit & Lokasi GPS
    val visitResult by viewModel.customerDetailResult.observeAsState()
    val visitHeader = visitResult?.data?.header
    val customerId = visitHeader?.customerId.orEmpty()

    val locationState by locationViewModel.locationState.collectAsState()

    // Status Loading berdasarkan StatusNetwork
    val isLoadingVisit = visitResult?.status == StatusNetwork.LOADING
    val isLoadingLocation = locationState?.status == StatusNetwork.LOADING
    val isLoading = isLoadingVisit || isLoadingLocation

    val loadingMessage = when {
        isLoadingLocation -> locationState?.message ?: "Mengambil Lokasi"
        isLoadingVisit -> visitResult?.message ?: "Memuat Data"
        else -> "Loading"
    }

    // Handle hasil Visit Detail jika Error
    LaunchedEffect(visitResult) {
        if (visitResult?.status == StatusNetwork.ERROR) {
            SnackbarManager.showSnackbar(
                SnackbarData(
                    message = visitResult?.message ?: "Gagal memuat data customer",
                    type = SnackbarType.ERROR
                )
            )
        }
    }

    // Handle hasil LocationState berdasarkan StatusNetwork
    LaunchedEffect(locationState) {
        when (locationState?.status) {
            StatusNetwork.SUCCESS -> {
                locationState?.data?.let { (lat, lng) ->
                    viewModel.onLocationUpdated(lat, lng)
                }
                locationViewModel.clearState()
            }

            StatusNetwork.ERROR -> {
                SnackbarManager.showSnackbar(
                    SnackbarData(
                        message = locationState?.message ?: "Gagal mendapatkan koordinat GPS",
                        type = SnackbarType.ERROR
                    )
                )
                locationViewModel.clearState()
            }

            else -> Unit
        }
    }

    // 3. Observe Foto KTP & NPWP dari PhotoViewModel (masing-masing 1 foto)
    val ktpPhotos by remember(customerId) {
        if (customerId.isNotEmpty()) {
            photoViewModel.observerPhotosInvoice(
                parentId = customerId,
                parentType = "KTP",
                parentFeature = FEATURE_UPDATE_DATA
            )
        } else {
            MutableStateFlow(emptyList())
        }
    }.collectAsState()

    val npwpPhotos by remember(customerId) {
        if (customerId.isNotEmpty()) {
            photoViewModel.observerPhotosInvoice(
                parentId = customerId,
                parentType = "NPWP",
                parentFeature = FEATURE_UPDATE_DATA
            )
        } else {
            MutableStateFlow(emptyList())
        }
    }.collectAsState()

    val ktpPhoto = ktpPhotos.firstOrNull()
    val npwpPhoto = npwpPhotos.firstOrNull()

    // 4. Picker Kamera & Galeri dengan Kompresi
    val (openCameraKtp, openGalleryKtp) = rememberPhotoPickerWithCompress(
        feature = "update_customer",
        typeFeature = "KTP",
        onPhotoPicked = { path ->
            if (customerId.isNotEmpty()) {
                ktpPhoto?.let { photoViewModel.deletePhoto(it) }
                photoViewModel.addPhoto(
                    parentId = customerId,
                    parentFeature = FEATURE_UPDATE_DATA,
                    parentType = "KTP",
                    path = path
                )
            }
        }
    )

    val (openCameraNpwp, openGalleryNpwp) = rememberPhotoPickerWithCompress(
        feature = "update_customer",
        typeFeature = "NPWP",
        onPhotoPicked = { path ->
            if (customerId.isNotEmpty()) {
                npwpPhoto?.let { photoViewModel.deletePhoto(it) }
                photoViewModel.addPhoto(
                    parentId = customerId,
                    parentFeature = FEATURE_UPDATE_DATA,
                    parentType = "NPWP",
                    path = path
                )
            }
        }
    )

    var showPickerSheet by remember { mutableStateOf(false) }
    var activeTarget by remember { mutableStateOf<ActivePhotoTarget?>(null) }

    val displaySalesLat = if (formState.currentLatitude != "0.0") {
        formState.currentLatitude
    } else {
        visitHeader?.startLatitude ?: "0.0"
    }

    val displaySalesLng = if (formState.currentLongitude != "0.0") {
        formState.currentLongitude
    } else {
        visitHeader?.startLongitude ?: "0.0"
    }


    // 5. Layout Utama dengan Overlay Loading
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLayout)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(Dimens.MediumMargin)
        ) {
            CustomTopBar(
                title = stringResource(R.string.text_update_customer),
                onBackClick = onBackClick
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // Card 1: Info Sales & Lokasi GPS Saat Ini
            CardInfoSalesLocation(
                salesName = "Achmad Muchlasin",
                date = FormatterDate.getCurrentDate(),
                latitude = displaySalesLat,
                longitude = displaySalesLng,
                onOpenMapsClick = {
                    openGoogleMaps(context, displaySalesLat, displaySalesLng)
                },
                onRefreshCoordinateClick = { locationViewModel.fetchLocation() }
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // Card 2: Detail Outlet & Alamat (Editable)
            visitHeader?.let { data ->
                CardDetailCustomerForUpdate(
                    data = data,
                    address = formState.address,
                    onAddressChange = viewModel::onAddressChange,
                    isUpdateCoordinate = formState.isUpdateCoordinate,
                    onUpdateCoordinateChange = viewModel::onUpdateCoordinateChange,
                    onOpenMapsClick = {
                        openGoogleMaps(context, data.customerLatitude, data.customerLongitude)
                    }
                )
                Spacer(Modifier.height(Dimens.MediumMargin))
            }

            // Card 3: Detail Pemilik & Foto Dokumen (KTP & NPWP)
            CardDetailOwner(
                focusManager = focusManager,
                ownerName = formState.ownerName,
                ownerPhone = formState.ownerPhone,
                ownerNik = formState.ownerNik,
                changeReason = formState.changeReason,
                ktpPhotoUri = ktpPhoto?.filePath.orEmpty(),
                npwpPhotoUri = npwpPhoto?.filePath.orEmpty(),
                onOwnerNameChange = viewModel::onOwnerNameChange,
                onOwnerPhoneChange = viewModel::onOwnerPhoneChange,
                onOwnerNikChange = viewModel::onOwnerNikChange,
                onChangeReasonChange = viewModel::onChangeReasonChange,
                onAddKtpPhoto = {
                    activeTarget = ActivePhotoTarget.KTP
                    showPickerSheet = true
                },
                onDeleteKtpPhoto = {
                    ktpPhoto?.let { photoViewModel.deletePhoto(it) }
                },
                onAddNpwpPhoto = {
                    activeTarget = ActivePhotoTarget.NPWP
                    showPickerSheet = true
                },
                onDeleteNpwpPhoto = {
                    npwpPhoto?.let { photoViewModel.deletePhoto(it) }
                }
            )

            Spacer(Modifier.height(Dimens.LargeMargin))
        }

        // Overlay Loading Lottie
        if (isLoading) {
            CustomLoadingDialog(message = loadingMessage)
        }
    }

    // BottomSheet Pilihan Kamera / Galeri
    PhotoPickerBottomSheet(
        show = showPickerSheet,
        onDismiss = { showPickerSheet = false },
        onCamera = {
            showPickerSheet = false
            when (activeTarget) {
                ActivePhotoTarget.KTP -> openCameraKtp()
                ActivePhotoTarget.NPWP -> openCameraNpwp()
                null -> Unit
            }
        },
        onGallery = {
            showPickerSheet = false
            when (activeTarget) {
                ActivePhotoTarget.KTP -> openGalleryKtp()
                ActivePhotoTarget.NPWP -> openGalleryNpwp()
                null -> Unit
            }
        }
    )
}