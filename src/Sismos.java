import java.util.ArrayList;
class sismos{
    private String region;
    private String Epicentro;
    private float Magnitud;
    public sismos(String region, String epicentro, float Magnitud) throws SismoInvalidoException {
        setRegion(region);
        setEpicentro(epicentro);
        setMagnitud(Magnitud);;
    }
    public void setRegion(String region) throws SismoInvalidoException {
        if(region!=null && !region.isEmpty()){
            this.region = region;
        }else{
            throw new SismoInvalidoException("No se ingreso un string");
        }
    }
    public void setEpicentro(String Epicentro) throws SismoInvalidoException {
        if(Epicentro!=null && !Epicentro.isEmpty()){
            this.Epicentro = Epicentro;
        }else{
         throw new SismoInvalidoException("No se ingreso un string");
        }
    }
    public void  setMagnitud(float magnitud) throws SismoInvalidoException {
        if(magnitud>0){
            this.Magnitud = magnitud;
        }else{
            throw new SismoInvalidoException("No se ingreso un float");
        }
    }
    public String getRegion() {
        return region;
    }
    public String getEpicentro() {
        return Epicentro;
    }
    public float getMagnitud() {
        return Magnitud;
    }
}