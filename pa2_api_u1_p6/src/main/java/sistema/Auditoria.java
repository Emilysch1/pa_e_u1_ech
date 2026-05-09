package sistema;


@InterceptorBinding
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditoria {

    /**
     * Método para registrar un evento de auditoría
     * @param evento - El evento a registrar
     */
    void registrar(Evento evento);
}

