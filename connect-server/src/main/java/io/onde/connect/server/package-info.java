/*
 * Copyright (c) 2026 The Onde Authors.
 * Licensed under the Business Source License 1.1.
 */

/**
 * Onde Connect — cross-organisation gRPC service per spec v2.3 §"Onde Connect".
 *
 * <p>This package will host the gRPC service that two organisations expose to each other for
 * verifiable event exchange. Implementation lands in week 7. Each instance must work with another
 * instance running at a peer organisation without requiring shared infrastructure or trust in
 * either party — that is the entire point of Onde Connect per spec v2.3.
 *
 * <p>The server uses {@code .owp} (from {@code onde-verify}) as the wire format for proofs and the
 * {@code .onde} contact card (from {@code connect-protocol}) for trust establishment.
 */
package io.onde.connect.server;
