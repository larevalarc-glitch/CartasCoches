/**
 * Clase que representa una carta de un juego de cartas de coches
 */
public class Carta {
    public final static int MOTOR = 1;
    public final static int POTENCIA = 2;
    public final static int VELOCIDAD = 3;
    public final static int CONSUMO = 4;
    // TODO 11: constantes

    //region atributos
    // TODO 12: atributos
    private String nombre;
    private String pais;
    private int potencia;
    private int velocidad;
    private int motor;
    private double consumo;


    //endregion

    /**
     * Constructor por defecto
     */
    public Carta() {
        // TODO 13: Carta 1
        this("","",0,0,0,0);
    }

    /**
     * Constructor con parámetros
     * @param nombre Nombre del modelo
     * @param pais País de fabricación
     * @param motor Centímetros cúbicos del motor
     * @param potencia Caballos de potencia
     * @param velocidad Velocidad máxima
     * @param consumo Consumo en litros a los 100 km
     */
        // TODO 14: Carta 2

    public Carta(String nombre, String pais, int potencia, int velocidad, int motor, double consumo) {
        this.nombre = nombre;
        this.pais = pais;
        this.potencia = potencia;
        this.velocidad = velocidad;
        this.motor = motor;
        this.consumo = consumo;
    }


    // region getters y setters
    // TODO 15: getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public int getMotor() {
        return motor;
    }

    public void setMotor(int motor) {
        this.motor = motor;
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }


    //endregion

    /**
     * Compara la carta actual con otra carta
     * @param otra Carta con la que comparar
     * @param caracteristica Característica a comparar, valores de 1 a 4
     * @return true si la carta actual gana o empata a la otra, false en caso contrario
     */
    public boolean gana(Carta otra, int caracteristica) {
        switch (caracteristica){
            case MOTOR:
                if (this.motor >= otra.getMotor()){
                    return true;
                } else {
                    return false;
                }
            case POTENCIA:
                if (this.potencia >= otra.getPotencia()){
                    return true;
                } else {
                    return false;
                }
            case VELOCIDAD:
                if (this.velocidad >= otra.getVelocidad()){
                    return  true;
                } else{
                    return false;
                }
            case CONSUMO:
                if (this.consumo <= otra.getConsumo()){
                    return true;
                }else {
                    return false;
                }


        }
        // TODO 16: gana
        return false;
    }

    /**
     * Pinta la carta por pantalla
     */
    public void pintar() {
        // TODO 17: pintar
        System.out.println("|----------------------|");
        System.out.printf("|%-22s|", nombre+ " ("+pais+")");
        System.out.println("|----------------------|");
        System.out.printf("|%-22s|", "Motor: "+motor+" cc");
        System.out.printf("|%-22s|", "Potencia: "+potencia+" CV");
        System.out.printf("|%-22s|", "Velocidad: "+velocidad+" km/h");
        System.out.printf("|%-22s|", "Consumo 100km: "+consumo+" l");
        System.out.println("|----------------------|");
    }

}
