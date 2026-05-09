package sistema;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditoria
public class AuditoriaInterceptor {

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        System.out.println("==================== INICIO DE AUDITORÍA ====================");
        
        // Obtener información del contexto
        String nombreClase = context.getTarget().getClass().getSimpleName();
        String nombreMetodo = context.getMethod().getName();
        System.out.println("Clase: " + nombreClase);
        System.out.println("Método invocado: " + nombreMetodo);
        
        // Obtener los parámetros del contexto
        Object[] parametros = context.getParameters();
        System.out.println("Cantidad de parámetros: " + (parametros != null ? parametros.length : 0));
        
        if (parametros != null && parametros.length > 0) {
            System.out.println("\n--- PARÁMETROS RECIBIDOS ---");
            for (int i = 0; i < parametros.length; i++) {
                Object param = parametros[i];
                System.out.println("Parámetro " + (i + 1) + ": " + (param != null ? param.getClass().getSimpleName() : "null"));
                
                // Si el parámetro es Usuario
                if (param instanceof Usuario) {
                    Usuario usuario = (Usuario) param;
                    System.out.println("\n--- DATOS DEL USUARIO ---");
                    System.out.println("Nombre: " + usuario.getNombre());
                    System.out.println("Apellido: " + usuario.getApellido());
                    System.out.println("Usuario completo: " + usuario.toString());
                }
                
                // Si el parámetro es Evento
                if (param instanceof Evento) {
                    Evento evento = (Evento) param;
                    System.out.println("\n--- DATOS DEL EVENTO ---");
                    System.out.println("Evento Crítico: " + evento.getCritico());
                    System.out.println("Evento Normal: " + evento.getNormal());
                    System.out.println("Evento completo: " + evento.toString());
                }
            }
        }
        
        // Registrar hora de inicio
        long tiempoInicio = System.currentTimeMillis();
        System.out.println("\nTiempo de inicio: " + tiempoInicio);
        
        // Ejecutar el método con context.proceed()
        Object resultado = null;
        try {
            System.out.println("\n--- EJECUTANDO MÉTODO ---");
            resultado = context.proceed();
            System.out.println("Método ejecutado exitosamente");
        } catch (Exception e) {
            System.err.println("Error al ejecutar método: " + e.getMessage());
            throw e;
        } finally {
            // Registrar hora de fin
            long tiempoFin = System.currentTimeMillis();
            long duracion = tiempoFin - tiempoInicio;
            System.out.println("\nTiempo de fin: " + tiempoFin);
            System.out.println("Duración de ejecución: " + duracion + " ms");
            System.out.println("==================== FIN DE AUDITORÍA ====================\n");
        }
        
        return resultado;
    }
}
