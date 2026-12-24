package com.example.businesscard


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import businesscard.app.shared.generated.resources.Res
import businesscard.app.shared.generated.resources._7_705_133_9001
import businesscard.app.shared.generated.resources.azamat
import businesscard.app.shared.generated.resources.azamat_zhapalakov
import businesscard.app.shared.generated.resources.kmp_dev
import businesscard.app.shared.generated.resources.kmp_developer
import businesscard.app.shared.generated.resources.zhapalakov_gmail_com
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview
fun BusinessCardScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xffd2e8d4)),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CentralBlock(modifier = Modifier.weight(1f))
        BottomBlock(modifier = Modifier.padding(30.dp))
    }
}

@Composable
fun CentralBlock(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(Res.drawable.azamat),
            contentDescription = "photo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(120.dp)

        )
        Text(
            text = stringResource(Res.string.azamat_zhapalakov),
            fontSize = 30.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding(top = 16.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            text = stringResource(Res.string.kmp_developer),
            fontSize = 30.sp,
            modifier = Modifier.padding(top = 16.dp),
            color = Color(0xff3ddc84)
        )
    }
}

@Composable
fun BottomBlock(modifier: Modifier) {

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = "Phone",
                tint = Color(0xff3ddc84)
            )
            Text(
                text = stringResource(Res.string._7_705_133_9001),
                modifier = Modifier.padding(start = 20.dp)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Share",
                modifier = Modifier,
                tint = Color(0xff3ddc84)
            )
            Text(
                text = stringResource(Res.string.kmp_dev),
                modifier = Modifier.padding(start = 20.dp)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Email",
                modifier = Modifier,
                tint = Color(0xff3ddc84)
            )
            Text(
                text = stringResource(Res.string.zhapalakov_gmail_com),
                modifier = Modifier.padding(start = 20.dp)
            )
        }

    }
}
