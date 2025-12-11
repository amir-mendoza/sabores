package sabores.prototype;

import sabores.modelo.Plato;
import java.util.List;

public interface MenuPrototype extends Cloneable {

    MenuPrototype clonar(); // método propio del patrón

    List<Plato> getPlatos(); // los platos que componen el menú

    String getNombre(); // nombre del menú o combo
}
