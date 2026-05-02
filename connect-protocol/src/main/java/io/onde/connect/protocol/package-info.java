/*
 * Copyright (c) 2026 The Onde Authors.
 * Licensed under the Business Source License 1.1.
 */

/**
 * Onde Connect — cross-organisation protocol per spec v2.3 §"Onde Connect".
 *
 * <p>This package will hold the {@code .onde} contact-card format, trust types, and any wire
 * structures specific to verifiable cross-org event exchange. Implementation lands in week 7; until
 * then, this repo carries placeholder modules so consumers can declare a dependency on the
 * canonical artifact coordinates without waiting for the full implementation.
 *
 * <p>Per spec v2.3, {@code .owp} (defined in {@code onde-verify}) is the wire format for proofs;
 * this protocol layer adds the cross-org metadata around it (mutual trust roots, exchange-session
 * identifiers, replay-protection nonces, etc.).
 */
package io.onde.connect.protocol;
