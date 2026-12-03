package com.sss.monikaapps.feature.market_map.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sss.monikaapps.common.component.CustomOutlineButton
import com.sss.monikaapps.common.component.CustomPrimaryButton
import com.sss.monikaapps.common.component.CustomTextField
import com.sss.monikaapps.common.theme.BodyPopSemiBold
import com.sss.monikaapps.common.theme.BorderColor
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.common.theme.Gray
import com.sss.monikaapps.common.theme.Primary
import com.sss.monikaapps.common.theme.TitlePopBold
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMapCommentBottomSheet(
    title: String,                      // contoh: "PASAR BABAKAN - 1"
    initialComment: String = "",
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var comment by rememberSaveable { mutableStateOf(initialComment) }

    // Animasi tutup dulu, baru panggil onDismiss
    fun closeSheet(after: () -> Unit = {}) {
        scope.launch { sheetState.hide() }.invokeOnCompletion {
            if (!sheetState.isVisible) {
                after()
                onDismiss()
            }
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        dragHandle = { BottomSheetDefaults.DragHandle() },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = Dimens.MediumMargin)
                .padding(bottom = 16.dp)
        ) {
            // Header: judul + tombol close
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Tambah Komentar Denah",
                    style = TitlePopBold.copy(fontSize = 22.sp),
                    color = Color.Black,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { closeSheet() }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Tutup",
                        tint = Gray
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Nama pasar
            Text(
                text = title,
                style = TitlePopBold.copy(fontSize = 16.sp),
                color = Primary
            )

            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = BorderColor.copy(alpha = 0.5f))
            Spacer(Modifier.height(20.dp))

            // Label field
            Text(
                text = "CATATAN / KETERANGAN",
                style = BodyPopSemiBold.copy(fontSize = 15.sp),
                color = Gray
            )

            Spacer(Modifier.height(12.dp))

            // Input multiline
            CustomTextField(
                value = comment,
                onValueChange = { comment = it },
                hint = "Masukkan catatan / keterangan...",
                isMultiline = true,
                showClearIcon = false,
                modifier = Modifier.heightIn(min = 96.dp),
                paddingStart = 16.dp,
                paddingEnd = 16.dp
            )

            Spacer(Modifier.height(28.dp))

            // Tombol aksi
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CustomOutlineButton(
                    text = "Batal",
                    modifier = Modifier.weight(1f),
                    onClick = { closeSheet() }
                )
                CustomPrimaryButton(
                    text = "Kirim",
                    modifier = Modifier.weight(1f),
                    enabled = comment.isNotBlank(),
                    onClick = { closeSheet { onSubmit(comment.trim()) } }
                )
            }
        }
    }
}