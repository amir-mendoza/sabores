package sabores.prototype;

import sabores.modelo.Plato;

import java.util.ArrayList;
import java.util.List;

public class ComboMarino implements MenuPrototype {

    private String nombre = "Combo marino";
    private List<Plato> platos = new ArrayList<>();

    public ComboMarino(List<Plato> platosBase) {
        this.platos.addAll(platosBase);
    }

    @Override
    public MenuPrototype clonar() {
        return new ComboMarino(new ArrayList<>(platos));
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
