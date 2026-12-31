/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import com.android.settingslib.spa.search.SpaSearchIndexablesProvider

/** Lists the searchable rows of Evolver for Settings search. */
class EvolverSearchIndexablesProvider : SpaSearchIndexablesProvider() {
    override val intentAction = ACTION_SEARCH_LANDING

    companion object {
        const val ACTION_SEARCH_LANDING = "org.evolution.evolver.action.SEARCH_LANDING"
    }
}
