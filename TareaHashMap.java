import java.util.HashMap;

public class TareaHashMap {
    public static void main(String[] args) {
        // 1. Crear el mapa
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Ana García");
        informacionPersonal.put("edad", 28);
        informacionPersonal.put("ciudad", "Quito");
        
        System.out.println("=== MAPA INICIAL ===");
        System.out.println(informacionPersonal);

        // 2. Acceder y modificar valores
        // Acceder a "ciudad" y cambiarlo
        String ciudadAnterior = (String) informacionPersonal.get("ciudad");
        informacionPersonal.put("ciudad", "Guayaquil");
        
        // Agregar nueva clave "profesion"
        informacionPersonal.put("profesion", "Desarrolladora Java");
        
        System.out.println("\n=== DESPUÉS DE MODIFICACIONES ===");
        System.out.println("Ciudad cambiada de '" + ciudadAnterior + "' a '" + informacionPersonal.get("ciudad") + "'");
        System.out.println("Profesión agregada: " + informacionPersonal.get("profesion"));

        // 3. Verificar existencia de claves
        boolean existeTelefono = informacionPersonal.containsKey("telefono");
        System.out.println("\n¿Existe la clave 'telefono'? " + existeTelefono);
        
        // Si no existe, agregarla con putIfAbsent
        informacionPersonal.putIfAbsent("telefono", "099-123-4567");
        System.out.println("Teléfono agregado: " + informacionPersonal.get("telefono"));

        // 4. Eliminar una clave
        Object edadEliminada = informacionPersonal.remove("edad");
        System.out.println("\nEdad eliminada: " + edadEliminada);

        // 5. Imprimir el resultado final
        System.out.println("\n=== CONTENIDO FINAL DEL MAPA ===");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println("- " + clave + ": " + informacionPersonal.get(clave));
        }
        
        System.out.println("\nMapa completo: " + informacionPersonal);
        System.out.println("Total de elementos: " + informacionPersonal.size());
    }
}