package com.sss.monikaapps.feature.market_map.presentation

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.ImageLoader
import coil.request.ErrorResult
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.sss.monikaapps.R
import com.sss.monikaapps.common.component.CustomLoadingView
import com.sss.monikaapps.common.component.CustomNotFoundAnimation
import com.sss.monikaapps.common.component.CustomSearch
import com.sss.monikaapps.common.component.CustomTopBar
import com.sss.monikaapps.common.constanta.ApiConstant
import com.sss.monikaapps.common.data.SnackbarType
import com.sss.monikaapps.common.data.StatusNetwork
import com.sss.monikaapps.common.model.SnackbarData
import com.sss.monikaapps.common.snackbar.SnackbarManager
import com.sss.monikaapps.common.theme.BackgroundLayout
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.feature.market_map.data.response.DataItemMarketMap
import com.sss.monikaapps.feature.market_map.presentation.component.AddMapCommentBottomSheet
import com.sss.monikaapps.feature.market_map.presentation.component.CardMarketMap
import com.sss.monikaapps.network.ApiConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import org.koin.androidx.compose.koinViewModel
import java.io.OutputStream

@Composable
fun MarketMapScreen(
    viewModel: MarketMapViewModel = koinViewModel(),
    onBackClick: () -> Unit,
    onShowImage: (url: String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope() // Scope untuk coroutine Snackbar jika suspend function

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val result by viewModel.marketMapState.collectAsStateWithLifecycle()
    val addCommentState by viewModel.addCommentState.collectAsStateWithLifecycle() // ✅ baru

    var selectedItem by remember { mutableStateOf<DataItemMarketMap?>(null) }
    LaunchedEffect(addCommentState?.status) {
        if (addCommentState?.status == StatusNetwork.SUCCESS) {
            selectedItem = null
            viewModel.resetAddCommentState()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLayout)
            .padding(Dimens.MediumMargin)

    ) {
        CustomTopBar(
            title = stringResource(R.string.list_map_market),
            iconSize = 30,
            onBackClick = onBackClick,
        )

        Spacer(modifier = Modifier.height(Dimens.MediumMargin))

        CustomSearch(
            query = searchQuery,
            onQueryChange = viewModel::onSearchQueryChanged
        )

        Spacer(modifier = Modifier.height(Dimens.MediumMargin))

        when (result.status) {
            StatusNetwork.LOADING -> {
                CustomLoadingView()
            }

            StatusNetwork.SUCCESS -> {
                val invoices = result.data?.data.orEmpty()
                if (invoices.isEmpty()) {
                    CustomNotFoundAnimation()
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(Dimens.SmallMargin)
                    ) {
                        items(
                            items = invoices,
                            key = { item -> item.pathPhoto.toString() }
                        ) { item ->
                            val imageUrl =
                                "${ApiConstant.urlDomain()}monika-view-image/denah_pasar/${item.pathPhoto}"

                            CardMarketMap(
                                data = item,
                                onClick = {
                                    onShowImage(imageUrl)
                                },
                                onDownloadClick = {
                                    scope.launch {
                                        // Tampilkan notifikasi awal
                                        SnackbarManager.showSnackbar(
                                            SnackbarData(
                                                "Mengunduh gambar...",
                                                SnackbarType.SUCCESS
                                            )
                                        )

                                        // Proses simpan gambar ke Galeri
                                        val isSuccess = saveImageToGallery(
                                            context = context,
                                            imageUrl = imageUrl,
                                            okHttpClient = ApiConfig.provideOkHttpClient()
                                        )

                                        // Tampilkan snackbar hasil
                                        if (isSuccess) {
                                            SnackbarManager.showSnackbar(
                                                SnackbarData(
                                                    "Gambar berhasil disimpan ke galeri",
                                                    SnackbarType.SUCCESS
                                                )
                                            )
                                        } else {
                                            SnackbarManager.showSnackbar(
                                                SnackbarData(
                                                    "Gagal menyimpan gambar",
                                                    SnackbarType.ERROR
                                                )
                                            )
                                        }
                                    }
                                },
                                onAddCommentClick = { selectedItem = item }
                            )
                        }
                    }
                }
            }

            StatusNetwork.ERROR -> {
                CustomNotFoundAnimation()
            }
        }

        selectedItem?.let { item ->
            AddMapCommentBottomSheet(
                title = "${item.nameMarket.orEmpty()} - LANTAI ${item.description}",          // ganti dengan field nama pasar Anda
                onDismiss = { selectedItem = null },
                onSubmit = { comment ->
                    Log.e("CHECK_DATA", "comment : $comment")
                    viewModel.addComment(
                        idMarket = item.idMarket.toString(), // ⚠️ sesuaikan dengan field id asli
                        comment = comment
                    )
                }
            )
        }
    }
}


private const val TAG = "MarketMapDownload"


suspend fun saveImageToGallery(
    context: Context,
    imageUrl: String,
    okHttpClient: OkHttpClient, // Pass OkHttpClient yang memiliki Auth Interceptor / Token
    fileName: String = "denah_pasar_${System.currentTimeMillis()}.jpg"
): Boolean = withContext(Dispatchers.IO) {
    try {
        Log.d(TAG, "Starting download for URL: $imageUrl")

        // 1. Buat ImageLoader menggunakan OkHttpClient yang memiliki token
        val loader = ImageLoader.Builder(context)
            .okHttpClient(okHttpClient)
            .build()

        val request = ImageRequest.Builder(context)
            .data(imageUrl)
            .allowHardware(false) // Memastikan bitmap dapat di-draw/compress
            .build()

        val result = loader.execute(request)

        if (result is ErrorResult) {
            Log.e(
                TAG,
                "Coil failed to load image: ${result.throwable.localizedMessage}",
                result.throwable
            )
            return@withContext false
        }

        if (result !is SuccessResult) {
            Log.e(TAG, "Coil result is not SuccessResult")
            return@withContext false
        }

        val bitmap = (result.drawable as BitmapDrawable).bitmap

        // 2. Simpan Bitmap ke MediaStore (Galeri)
        return@withContext writeBitmapToGallery(context, bitmap, fileName)

    } catch (e: Exception) {
        Log.e(TAG, "Unhandled exception during saveImageToGallery: ${e.message}", e)
        return@withContext false
    }
}

private fun writeBitmapToGallery(context: Context, bitmap: Bitmap, fileName: String): Boolean {
    val contentValues = ContentValues().apply {
        put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
        put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            put(MediaStore.MediaColumns.RELATIVE_PATH, "Pictures/DenahPasar")
            put(MediaStore.MediaColumns.IS_PENDING, 1)
        }
    }

    val resolver = context.contentResolver
    val imageUri: Uri? =
        resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)

    if (imageUri == null) {
        Log.e(TAG, "MediaStore insert returned null URI")
        return false
    }

    return try {
        resolver.openOutputStream(imageUri)?.use { stream: OutputStream ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)
        } ?: return false

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            contentValues.clear()
            contentValues.put(MediaStore.MediaColumns.IS_PENDING, 0)
            resolver.update(imageUri, contentValues, null, null)
        }

        Log.d(TAG, "Successfully saved to gallery: $fileName")
        true
    } catch (e: Exception) {
        Log.e(TAG, "Failed to write bitmap to stream: ${e.message}", e)
        false
    }
}