/*
 * SimpleKiss is under Kyouroga - https://github.com/Kyouroga/SimpleKiss
 * Copyright (C) 2026 kyouroga
 *
 * This software is licensed under the GNU General Public License, version 3.
 * You are free to use, modify, and redistribute this software under the terms
 * of the GPL as published by the Free Software Foundation.
 *
 * This program is provided without any warranty, including but not limited to
 * the warranties of merchantability or fitness for a particular purpose.
 *
 * For the full license text, see:
 * https://www.gnu.org/licenses/gpl-3.0.html
 */
package org.kyouroga.simplekiss.storage;

import java.util.HashMap;
import java.util.Optional;
import java.util.UUID;

/**
 * Keeps player interaction preferences in memory for the lifetime of the plugin.
 */
public final class PlayerPreferenceStore {
    private final HashMap<UUID, Boolean> preferences = new HashMap<>();

    public synchronized Optional<Boolean> findEnabled(UUID playerId) {
        return Optional.ofNullable(preferences.get(playerId));
    }

    public synchronized boolean isEnabled(UUID playerId) {
        return preferences.getOrDefault(playerId, true);
    }

    public synchronized void setEnabled(UUID playerId, boolean enabled) {
        preferences.put(playerId, enabled);
    }
}
