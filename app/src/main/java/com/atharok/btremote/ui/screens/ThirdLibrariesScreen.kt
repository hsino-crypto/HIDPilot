
package com.atharok.btremote.ui.screens

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.atharok.btremote.R
import com.atharok.btremote.common.utils.AppIcons
import com.atharok.btremote.domain.entities.ThirdLibrary
import com.atharok.btremote.ui.components.AppScaffold
import com.atharok.btremote.ui.components.MaterialFilledTonalButton
import com.atharok.btremote.ui.components.NavigateUpIconButton
import com.atharok.btremote.ui.components.TextMedium
import com.atharok.btremote.ui.components.TextNormalSecondary

@Composable
fun ThirdLibrariesScreen(
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    StatelessThirdLibrariesScreen(
        libraries = ThirdLibrary.entries,
        navigateUp = navigateUp,
        modifier = modifier
    )
}

@Composable
fun StatelessThirdLibrariesScreen(
    libraries: List<ThirdLibrary>,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    AppScaffold(
        title = stringResource(id = R.string.third_party_library),
        modifier = modifier,
        navigateUp = {
            NavigateUpIconButton(navigateUp)
        }
    ) { innerPadding ->

        LazyColumn(
            contentPadding = innerPadding,
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(id = R.dimen.padding_medium)
            )
        ) {
            item {
                TextNormalSecondary(
                    text = stringResource(
                        id = R.string.third_party_libraries_description
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = dimensionResource(
                                id = R.dimen.padding_max
                            ),
                            vertical = dimensionResource(
                                id = R.dimen.padding_medium
                            )
                        )
                )
            }

            items(
                items = libraries,
                key = { it.name }
            ) { library ->
                ThirdLibraryItem(
                    library = library,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = dimensionResource(
                                id = R.dimen.padding_max
                            )
                        )
                )
            }
        }
    }
}

@Composable
private fun ThirdLibraryItem(
    library: ThirdLibrary,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.padding_max)),
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(id = R.dimen.padding_small)
            )
        ) {
            TextMedium(
                text = stringResource(id = library.title),
                maxLines = 2
            )

            TextNormalSecondary(
                text = stringResource(id = library.id),
                maxLines = 2
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = dimensionResource(id = R.dimen.padding_small)
                    ),
                horizontalArrangement = Arrangement.spacedBy(
                    dimensionResource(id = R.dimen.padding_small)
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ButtonOpenInBrowser(
                    textId = library.codeHost,
                    urlId = library.codeUrl,
                    modifier = Modifier.weight(1f)
                )

                ButtonOpenInBrowser(
                    textId = library.license,
                    urlId = library.licenseUrl,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun ButtonOpenInBrowser(
    @StringRes textId: Int,
    @StringRes urlId: Int,
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current,
    uriHandler: UriHandler = LocalUriHandler.current
) {
    MaterialFilledTonalButton(
        onClick = {
            uriHandler.openUri(context.getString(urlId))
        },
        modifier = modifier,
        text = stringResource(id = textId),
        icon = AppIcons.OpenInBrowser
    )
}
