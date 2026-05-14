package entities;

import java.io.Serializable;

/**
 * Base interface for contact data records.
 */
public sealed interface ContactProxy extends Serializable permits PersonProxy, OrgProxy {

}

