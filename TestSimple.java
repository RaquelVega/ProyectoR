public class TestSimple {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA SIMPLE DEL SISTEMA ===");
        
        // 1. Probar conexión
        System.out.println("\n1. PROBANDO CONEXIÓN...");
        boolean conexionExitosa = ConexionBD.probarConexion();
        
        if (!conexionExitosa) {
            System.out.println(" Error de conexión. Verifica:");
            System.out.println("1. MySQL está ejecutándose");
            System.out.println("2. La base de datos 'plataforma_apoyo' existe");
            System.out.println("3. Las credenciales son correctas");
            return;
        }
        
        System.out.println(" ¡Conexión exitosa!");
        
        // 2. Inicializar base de datos (crear tablas)
        System.out.println("\n2. INICIALIZANDO BASE DE DATOS...");
        DatabaseInitializer.initializeDatabase();
        
        // 3. Crear un usuario simple
        System.out.println("\n3. CREANDO USUARIO DE PRUEBA...");
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        
        try {
            // Crear usuario inversionista simple
            Usuario usuario = new Usuario(
                "Test Usuario", 
                "test@email.com", 
                "123456", 
                "Guatemala"
            );
            
            boolean usuarioCreado = usuarioDAO.crearUsuario(usuario, "Inversionista");
            System.out.println("Usuario creado: " + (usuarioCreado ? " SÍ" : " NO"));
            
            if (usuarioCreado) {
                // Verificar que se guardó
                Usuario usuarioRecuperado = usuarioDAO.obtenerUsuarioPorCorreo("test@email.com");
                if (usuarioRecuperado != null) {
                    System.out.println("Usuario recuperado: " + usuarioRecuperado.getNombre());
                    System.out.println("Correo: " + usuarioRecuperado.getCorreo());
                } else {
                    System.out.println(" No se pudo recuperar el usuario");
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error durante las pruebas: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Cerrar conexión
        ConexionBD.cerrarConexion();
        System.out.println("\n=== PRUEBA COMPLETADA ===");
    }
}