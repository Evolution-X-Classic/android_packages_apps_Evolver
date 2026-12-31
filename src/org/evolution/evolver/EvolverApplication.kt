/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.app.Application
import android.content.Context
import com.android.settingslib.spa.framework.common.SpaEnvironmentFactory

class EvolverApplication : Application() {
    // Not onCreate(): the search provider is published before that and needs the environment.
    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        SpaEnvironmentFactory.reset(EvolverSpaEnvironment(this))
    }
}
