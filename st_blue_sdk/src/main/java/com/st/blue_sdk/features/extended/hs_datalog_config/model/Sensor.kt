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
data class Sensor(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("sensorDescriptor") val sensorDescriptor: SensorDescriptor,
    @SerialName("sensorStatus") val sensorStatus: SensorStatus
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true

        if (javaClass != other?.javaClass) return false

        other as Sensor

        if (id != other.id) return false

        return true
    }

    override fun hashCode(): Int {
        var result = id
        result = 31 * result + name.hashCode()
        result = 31 * result + sensorDescriptor.hashCode()
        result = 31 * result + sensorStatus.hashCode()
        return result
    }
}
