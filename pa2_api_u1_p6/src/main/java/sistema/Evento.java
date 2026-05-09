package sistema;

public class Evento {

    private String critico;
    private String normal;

    public Evento() {
    }

    public Evento(String critico, String normal) {
        this.critico = critico;
        this.normal = normal;
    }

    public String getCritico() {
        return critico;
    }

    public void setCritico(String critico) {
        this.critico = critico;
    }

    public String getNormal() {
        return normal;
    }

    public void setNormal(String normal) {
        this.normal = normal;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "critico='" + critico + '\'' +
                ", normal='" + normal + '\'' +
                '}';
    }
}
