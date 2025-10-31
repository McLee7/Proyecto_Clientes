Proyecto Final App Gestión de clientes
Proyecto Java que permite gestionar clientes mediante un menú en consola.
Permite agregar, listar, actualizar y eliminar clientes, así como buscar por ciudad.
Utiliza JPA/Hibernate para persistir los datos en MySQL.

Requisitos:
XAMPP corriendo los modulos Apache y MySQL (Debe coincidir el puerto 3306 entre XAMPP Y MySQL)
MySQL (Workbench local o MyAdmin online) 
IntelliJ IDEA o IDE similar

***************Crear la base de datos***************

MySQL:
crea un nuevo Schema llamado "clientes". Acepta en APPLY.
Entonces ejecuta el siguiente código en Query 1 (por ejemplo):

CREATE DATABASE clientes CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER 'clientes_user'@'localhost' IDENTIFIED BY 'clientes_pass';
GRANT ALL PRIVILEGES ON clientes.* TO 'clientes_user'@'localhost';
FLUSH PRIVILEGES;

Aquí acabaría la parte de MySQL, lo demás lo realizaremos en el IDE, solo
volveremos para comprobar que los datos estás siendo guardados correctamente.

!!!!!!!!!!!!!!
Es vital saber que en persistence-xml es donde realizaremos la conexión 
con la base de datos.
Es importante que en persistence.xml, en la línea de código 17,
dentro de properties, el valor antes de "?serverTimezone" sea el mismo que el
nombre que le vayamos a dar a al Scheme de MySQL.
Dos líneas más abajo deberíamos introducir la contraseña también, en caso de que la tengamos.