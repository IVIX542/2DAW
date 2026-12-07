# ---------------------------------------------------------------------------------------
empleado = " id: emp-4521 , NOMBRE: marta gómez , DEPARTAMENTO: desarrollo software "

empleado.strip()

id = empleado[empleado.index(":", 0)+2 : empleado.index(",")]
print(id)

nombre = empleado[empleado.index(":", empleado.find(id)) : 10];
print(nombre)