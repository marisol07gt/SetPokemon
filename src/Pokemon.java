public class Pokemon implements Capturable {
    private String name;
    private String  tipoPrincipal;
    private String  tipoSecundario ;
    private int  numeroPokedex;

    public Pokemon(String name, String tipoPrincipal, String tipoSecundario, int numeroPokedex) {
        this.name = name;
        this.tipoPrincipal = tipoPrincipal;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTipoPrincipal() {
        return tipoPrincipal;
    }
    public void setTipoPrincipal(String tipoPrincipal) {
        this.tipoPrincipal = tipoPrincipal;
    }
    public String getTipoSecundario() {
        return tipoSecundario;
    }
    public void setTipoSecundario(String tipoSecundario) {
        this.tipoSecundario = tipoSecundario;
    }
    public int getNumeroPokedex() {
        return numeroPokedex;
    }
    public void setNumeroPokedex(int numeroPokedex) {
        this.numeroPokedex = numeroPokedex;
    }
    @Override
    public String toString() {
        return name + " - #" + numeroPokedex;
    }

    @Override
    public String obtenerInformacion() {
        return "Pokemon{" + "name=" + name + ", tipoPrincipal=" + tipoPrincipal + ", tipoSecundario=" + tipoSecundario + ", numeroPokedex=" + numeroPokedex + '}';
    }

}

