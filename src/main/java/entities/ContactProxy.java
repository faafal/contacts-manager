package entities;

import java.io.Serializable;

public sealed interface ContactProxy extends Serializable permits PersonProxy, OrgProxy {

}

