public class PokemonLegendario extends Pokemon {
    private String ubicacionEspecial;
    public PokemonLegendario(String name, String tipoPrincipal, String tipoSecundario, int numeroPokedex, String ubicacionEspecial) {
        super(name, tipoPrincipal, tipoSecundario, numeroPokedex);
        this.ubicacionEspecial = ubicacionEspecial;
    }
    public String getUbicacionEspecial() {
        return ubicacionEspecial;
    }
    @Override
    public String obtenerInformacion() {
        return super.obtenerInformacion() + ", legemndario, ubicacion: " + ubicacionEspecial;
    }
}
