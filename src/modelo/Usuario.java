package modelo;

public class Usuario {
    private int usuId;
    private String usuCedula;
    private String usuContrasena;
    private String usuRol;
    private boolean usuActivo;

    public Usuario() {
    }

    public Usuario(int usuId, String usuCedula, String usuContrasena, String usuRol, boolean usuActivo) {
        this.usuId = usuId;
        this.usuCedula = usuCedula;
        this.usuContrasena = usuContrasena;
        this.usuRol = usuRol;
        this.usuActivo = usuActivo;
    }

    public int getUsuId() { return usuId; }
    public void setUsuId(int usuId) { this.usuId = usuId; }
    public String getUsuCedula() { return usuCedula; }
    public void setUsuCedula(String usuCedula) { this.usuCedula = usuCedula; }
    public String getUsuContrasena() { return usuContrasena; }
    public void setUsuContrasena(String usuContrasena) { this.usuContrasena = usuContrasena; }
    public String getUsuRol() { return usuRol; }
    public void setUsuRol(String usuRol) { this.usuRol = usuRol; }
    public boolean isUsuActivo() { return usuActivo; }
    public void setUsuActivo(boolean usuActivo) { this.usuActivo = usuActivo; }

    @Override
    public String toString() {
        return usuCedula + " - " + usuRol;
    }
}
