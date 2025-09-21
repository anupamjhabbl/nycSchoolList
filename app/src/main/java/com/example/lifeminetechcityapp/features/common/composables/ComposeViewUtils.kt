package com.example.lifeminetechcityapp.features.common.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lifeminetechcityapp.R

/**
 * A utility object providing common Jetpack Compose UI elements.
 */
object ComposeViewUtils {
    @Composable
    fun TitleTextView(
        text: String,
        modifier: Modifier = Modifier,
        textAlign: TextAlign = TextAlign.Left,
        fontSize: TextUnit = 20.sp,
        textColor: Color = MaterialTheme.colorScheme.surface
    ) {
        Text(
            text = text,
            modifier = modifier,
            color = textColor,
            fontSize = fontSize,
            fontWeight = FontWeight.W600,
            textAlign = textAlign,
            fontFamily = MaterialTheme.typography.bodyLarge.fontFamily
        )
    }

    @Composable
    fun TextView(
        text: String,
        modifier: Modifier = Modifier,
        textAlign: TextAlign = TextAlign.Left,
        fontSize: TextUnit = 16.sp,
        textColor: Color = MaterialTheme.colorScheme.onPrimary,
        fontWeight: FontWeight = FontWeight.W400,
        maxLines: Int = Int.MAX_VALUE,
        textDecoration: TextDecoration = TextDecoration.None
    ) {
        Text(
            text = text,
            modifier = modifier,
            color = textColor,
            fontSize = fontSize,
            fontWeight = fontWeight,
            textAlign = textAlign,
            maxLines = maxLines,
            fontFamily = MaterialTheme.typography.bodyMedium.fontFamily,
            textDecoration = textDecoration,
            overflow = TextOverflow.Ellipsis
        )
    }

    /**
     * A composable function for displaying a full-screen error message.
     * It includes a title, a detailed error message, and an optional action button.
     *
     * @param errorString The detailed error message to be displayed.
     * @param hasActionButton Whether to display an action button (e.g., a retry button).
     * @param onActionButtonClick A lambda to be invoked when the action button is clicked.
     */
    @Composable
    fun FullScreenErrorComposable(
        errorString: String,
        hasActionButton: Boolean = false,
        onActionButtonClick: () -> Unit = {},
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            TitleTextView(
                text = stringResource(R.string.generic_error),
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            TextView(
                text = errorString,
                fontSize = 18.sp,
                modifier = Modifier.padding(horizontal = 16.dp),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (hasActionButton) {
                Button(
                    onClick = onActionButtonClick,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.surface)
                ) {
                    TitleTextView(
                        text = stringResource(R.string.retry),
                        textColor = MaterialTheme.colorScheme.onSecondary,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }

    /**
     * A composable function for displaying a full-screen loading indicator.
     * It shows a centered [CircularProgressIndicator].
     */
    @Composable
    fun FullScreenLoading() {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(40.dp),
                color = MaterialTheme.colorScheme.surfaceTint,
                strokeWidth = 3.dp
            )
        }
    }
}
