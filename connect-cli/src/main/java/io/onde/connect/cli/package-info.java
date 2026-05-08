/*
 * Copyright (c) 2026 Aryamind SARL. All rights reserved.
 *
 * This file is part of Onde commercial software.
 * Use is governed by the proprietary license at the repository root
 * (see LICENSE file). Commercial license terms apply.
 *
 * Unauthorized copying, distribution, modification, or use of this
 * file, via any medium, is strictly prohibited.
 */

/**
 * Onde Connect — operator CLI subcommand provider per spec v2.3 §"Onde Connect".
 *
 * <p>This package will provide the {@code trust} subcommand that plugs into the open-source {@code
 * onde-cli}: import a peer's {@code .onde} contact card, list known trust roots, revoke a peer,
 * etc. Implementation lands in week 7.
 *
 * <p>The CLI subcommand is a thin wrapper around {@code connect-protocol} and {@code
 * connect-server}; no operational logic lives here, only argument parsing and result rendering.
 */
package io.onde.connect.cli;
