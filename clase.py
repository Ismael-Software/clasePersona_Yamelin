class Persona:

    def __init__(self, nombre, aPaterno, edad):
        self.nombre = nombre
        self.aPaterno = aPaterno
        self.edad = edad

    def saludar(self):
        print("Hola!!")

    def mostrarInfo(self):
        print("Nombre: ", self.nombre, 
              "\nApellido: ", self.aPaterno, 
              "\nEdad: ", self.edad)

    def comer(self):
        print("Estoy comiendo")


# Instancia de Profesor
nombreProfesor = input("Nombre del profesor: ")
apellidoProfesor = input("Apellido Paterno del profesor: ")
edadProfesor = int(input("Edad del profesor: "))
profesor = Persona(nombreProfesor, apellidoProfesor, edadProfesor)
profesor.saludar()
profesor.mostrarInfo()
profesor.comer()

# Instancia de Alumno
nombreAlumno = input("\nNombre del alumno: ")
apellidoAlumno = input("Apellido Paterno del alumno: ")
edadAlumno = int(input("Edad del alumno: "))
alumno = Persona(nombreAlumno, apellidoAlumno, edadAlumno)
alumno.saludar()
alumno.mostrarInfo()
alumno.comer()

# Instancia de Vendedor
nombreVendedor = input("\nNombre del vendedor: ")
apellidoVendedor = input("Apellido Paterno del vendedor: ")
edadVendedor = int(input("Edad del vendedor: "))
vendedor = Persona(nombreVendedor, apellidoVendedor, edadVendedor)
vendedor.saludar()
vendedor.mostrarInfo()
vendedor.comer()

# Instancia de Chofer
nombreChofer = input("\nNombre del Chofer: ")
apellidoChofer = input("Apellido Paterno del Chofer: ")
edadChofer = int(input("Edad del Chofer: "))
chofer = Persona(nombreChofer, apellidoChofer, edadChofer)
chofer.saludar()
chofer.mostrarInfo()
chofer.comer()


        
#profesor = Persona("Alejandro", "Jurarez", 34)
#profesor.saludar()
#profesor.mostrarInfo()
#profesor.comer()

#alumno = Persona("Esteban", "Castro", 17)
#alumno.saludar()
#alumno.mostrarInfo()
#alumno.comer()

#vendedor = Persona("Marco Antonio", "Zapatilla", 58)
#vendedor.saludar()
#vendedor.mostrarInfo()
#vendedor.comer()

#print(profesor.nombre, " - ", profesor.aPaterno," - ", profesor.edad)
#print(alumno.nombre, " - ", alumno.aPaterno, " - ", alumno.edad)
#print(vendedor.nombre, " - ", vendedor.aPaterno, " - ", vendedor.edad)