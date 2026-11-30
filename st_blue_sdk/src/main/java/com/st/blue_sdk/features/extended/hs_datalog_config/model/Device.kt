/*
 * Copyright (c) 2022(-0001) STMicroelectronics.
 * All rights reserved.
 * This software is licensed under terms that can be found in the LICENSE file in
 * the root directory of this software component.
 * If no LICENSE file comes with this software, it is provided AS-IS.
 */
package com.st.blue_sdk.features.extended.hs_datalog_config.model

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class Device(
    @SerialName("deviceInfo") var deviceInfo: DeviceInfo? = null,
    @SerialName("sensor") var sensors: List<Sensor>? = emptyList(),
    @SerialName("tagConfig") var tags: TagConfig? = null
)
