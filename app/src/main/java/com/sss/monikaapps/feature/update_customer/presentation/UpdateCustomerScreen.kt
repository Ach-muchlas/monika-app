package com.sss.monikaapps.feature.update_customer.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.sss.monikaapps.R
import com.sss.monikaapps.common.component.CustomTopBar
import com.sss.monikaapps.common.formatter.FormatterDate
import com.sss.monikaapps.common.theme.BackgroundLayout
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.feature.update_customer.presentation.component.CardInfoSalesLocation

@Composable
fun UpdateCustomerScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLayout)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(Dimens.MediumMargin)
        ) {

            CustomTopBar(
                title = stringResource(R.string.text_update_customer), onBackClick = {
                })

            Spacer(Modifier.height(Dimens.MediumMargin))

            CardInfoSalesLocation(
                salesName = "Achmad Muchlasin",
                date = FormatterDate.getCurrentDate(),
                latitude = "0.0",
                longitude = "0.0",
                onOpenMapsClick = {},
                onRefreshCoordinateClick = {})
        }
    }
}