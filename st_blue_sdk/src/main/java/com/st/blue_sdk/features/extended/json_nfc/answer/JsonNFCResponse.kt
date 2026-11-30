package com.st.blue_sdk.features.extended.json_nfc.answer

import androidx.annotation.Keep
import com.st.blue_sdk.features.FeatureField
import com.st.blue_sdk.logger.Loggable
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class JsonNFCResponse(
    val supportedModes: FeatureField<JsonReadModesResult?>
) : Loggable {
    override val logHeader = supportedModes.logHeader

    override val logValue: String = supportedModes.logValue

    override val logDoubleValues: List<Double> = listOf()
}
