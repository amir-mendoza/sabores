package sabores.prototype;

import sabores.modelo.Plato;

import java.util.ArrayList;
import java.util.List;

public class MenuDelDia implements MenuPrototype {

    private String nombre = "Menú del día";
    private List<Plato> platos = new ArrayList<>();

    public MenuDelDia(List<Plato> platosBase) {
        this.platos.addAll(platosBase);
    }

    @Override
    public MenuPrototype clonar() {
        return new MenuDelDia(new ArrayList<>(platos));
    }

    @Override
    public List<Plato> getPlatos() {
        return platos;
    }

    @Override
    public String getNombre() {
        return nombre;
    }
}
