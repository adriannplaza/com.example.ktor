package com.dam2.module
/* Esta clase Objeto va a simular la Base de Datos
Va a tener el listado de Alumnos
Y va a simular el CRUD como BBDD
 */
object GestionAlumnos {
    //Esta es la tabla de Alumnos:
    private val alumnos = mutableListOf<Alumno>(
        Alumno(1,"Paco","paco@educa.jcyl.es", Curso.DAM2,listOf(Asignatura.PSP, Asignatura.PMDM, Asignatura.DI)),
        Alumno(2,"Juan","juan@educa,jcyl.es", Curso.DAM1,listOf(Asignatura.IPE, Asignatura.ADD)),
        Alumno(3,"María","maria@educa.jcyl.es", Curso.DAM2,listOf(Asignatura.SGE, Asignatura.PSP, Asignatura.DI)),
        Alumno(4,"Rosana","rosana@educa.jcyl.es", Curso.SMR1,listOf(Asignatura.SOM, Asignatura.AW, Asignatura.RL))
    )
    //Simular las acciones de BBDD: Select, Insert, Update, Delete
    //Select:
    fun getAlumnos() : List<Alumno> = alumnos

    fun getAlumnoByNombre(nombre: String) : List<Alumno> = alumnos.filter {
        it.nombre == nombre
    }
    fun getAlumnoByID(id: Int) : Alumno? = alumnos.find{
        it.id == id
    }
    //INSERT
    fun addAlumno(alumno: Alumno){
        if (alumno.id != null && alumno.id > 0){
            val alumnoTemp = getAlumnoByID(alumno.id)
            if (alumnoTemp!=null){
                throw IllegalArgumentException("el ID ${alumno.id} ya existe!!")
            } else{
                alumnos.add(alumno)
            }
        } else{
            alumno.id = alumnos.map { it.id }.max().plus(1)
        }
    }
}