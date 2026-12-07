# ---------------------------------------------------------------------------------------

# --------------------------------------Ejercicio 1--------------------------------------
# Variables
LONGITUD_MINIMA = 6
usuario = input("Introduce tu nombre de usuario: ")
correo = input("Introduce tu correo electrónico: ")
contrasenia = input("Introduce tu contraseña: ")

# Funcionalidad principal
usuario = usuario.lower()

correo = correo.strip()
correo = correo.lower()

long_contrasenia = len(contrasenia)

usuario_a = usuario.startswith("a")

correo_correcto = "@" in correo

# print(usuario)
# print(correo)
# print(long_contrasenia)
# print(usuario_a)
# print(correo_correcto)

mensaje = ""

if(len(usuario) < 4 or long_contrasenia < LONGITUD_MINIMA or not correo_correcto):
    mensaje = "Existen errores en los datos introducidos"
else:
    mensaje = "Registro válido"

# Mensaje final
print("==== DATOS DE REGISTRO ====\n"
    f"Nombre de usuario: {usuario}\n"
    f"Correo electrónico: {correo}\n"
    f"Longitud de la contraseña: {long_contrasenia}\n"
    f"Comienza por 'a': {usuario_a}\n"
    f"Contiene '@': {correo_correcto}\n"
    f"Resultado: {mensaje}")


# --------------------------------------Ejercicio 2--------------------------------------
temperaturas = [18.5, 22.0, 16.5, 30.0, 27.5, 19.0, 32.5, 24.0, 15.5, 28.0]

# print inpormativo
print("TEMPERATURAS SUPERIORES A 25º")

# Primer bucle
for temperatura in temperaturas:

    # Si es mayor a 25, la imprime por pantalla
    if temperatura > 25:
        print(temperatura)

# Segundo bucle
num_temps = 0
suma = 0
minima = temperaturas[0]

for i in range(len(temperaturas)):
    num_temps += 1
    suma += temperaturas[i]

    if(minima > temperaturas[i]):
        minima = temperaturas[i]

media = suma / num_temps

print("\nESTADÍSTICAS")
print(f"Número de temperaturas: {num_temps}")
print(f"Suma total: {suma}")
print(f"Teperatura media: {media}")
print(f"Teperatura mínima: {minima}")

# Modificación de listas
# Añadir temperatura de 21.5
temperaturas.append(21.5)

# Eliminar al temperatura 16.5
temperaturas.remove(16.5)

# Ordenar de menor a mayor las temperaturas
temperaturas.sort()

# Mostrar lista resultante
print("\nLISTA DE TEMPERATURAS ACTUALIZADA"
     f"\n{temperaturas}")

# Imprimir temperaturas inferiores a 20
print("\nTEMPERATURAS IGUALES O SUPERIORES A 20ª")

for temperatura in temperaturas:
    if temperatura < 20:
        continue

    print(temperatura)



# --------------------------------------Ejercicio 3--------------------------------------
reservas = [
    {"cliente": "Ana García", "confirmada": False},
    {"cliente": "Luis Perez", "confirmada": True},
    {"cliente": "Marta Lopez", "confirmada": False}
]
menu = (
    "\n===== GESTOR DE RESERVAS =====\n"
    "1. Mostrar todas las reservas\n"
    "2. Añadir una nueva reserva\n"
    "3. Confirmar una reserva\n"
    "4. Mostrar reservas pendientes\n"
    "5. Salir"
)

print(menu)
opcion = int(input("\nIntroduce una opción: "))

while opcion != 5:
    match opcion:
        case 1:
            print("\nTODAS LAS RESERVAS")

            for i in range(len(reservas)):
                reserva = reservas[i]
                print(f"Reserva {i + 1}: {reserva['cliente']} - "
                      f"Confirmada: {reserva['confirmada']}")

        case 2:
            cliente = input("Introduce el nombre del cliente: ")
            reservas.append({"cliente": cliente, "confirmada": False})
            print("Reserva añadida.")

        case 3:
            for i in range(len(reservas)):
                print(f"{i + 1}. {reservas[i]['cliente']}")

            numero = int(input("Número de la reserva que quieres confirmar: "))

            if numero >= 1 and numero <= len(reservas):
                reservas[numero - 1]["confirmada"] = True
                print("Reserva confirmada.")
            else:
                print("Número de reserva incorrecto.")

        case 4:
            hay_pendientes = False

            print("\nRESERVAS PENDIENTES")
            for reserva in reservas:
                if not reserva["confirmada"]:
                    print(reserva["cliente"])
                    hay_pendientes = True

            if not hay_pendientes:
                print("No hay reservas pendientes.")

        case 5:
            print("¡Hasta pronto!")
            break

        case _:
            print("Opción incorrecta")

    print(menu)
    opcion = int(input("\nIntroduce una opción: "))