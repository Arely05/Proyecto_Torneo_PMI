package Pojo;

public class Equipo {
    String nombreEquipo;
    String nombreCap;
    String TelefonoContacto;
    String HoraIns;
    String FechaIns;
    String Paga;

    public String getPaga() {
        return Paga;
    }

    public void setPaga(String paga) {
        Paga = paga;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getNombreCap() {
        return nombreCap;
    }

    public void setNombreCap(String nombreCap) {
        this.nombreCap = nombreCap;
    }

    public String getTelefonoContacto() {
        return TelefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        TelefonoContacto = telefonoContacto;
    }

    public String getHoraIns() {
        return HoraIns;
    }

    public void setHoraIns(String horaIns) {
        HoraIns = horaIns;
    }

    public String getFechaIns() {
        return FechaIns;
    }

    public void setFechaIns(String fechaIns) {
        FechaIns = fechaIns;
    }
}
