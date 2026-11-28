package Control;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

// ESTA TERMINADO

public class FabLab {
    private static final DateTimeFormatter F_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter F_HORA =
            DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private Laboratorio [] myLaboratorios;
    private ArrayList<Recurso> myRecursos; //
    private ArrayList<Curso> myCursos;
    private HashSet<Instructor> myInstructores;
    private HashSet<Participante> myParticipantes;
    private ArrayList<SolicitudInscripcion> mySolicitudes;
  
    public FabLab() {
        this.crearEspacioMemoria();
        this.crearInventario();
        this.crearLaboratorio();
        this.crearUsuariosBase();
        this.crearCursoBase();
        this.crearCursoBase2();
        this.crearCursoEnCertificacion();
        this.crearCursoCerrar();
        this.crearCursoPruebaInformes();
        /*
        for (int i = 0; i < this.myLaboratorios.length; i++){
            System.out.println(this.myLaboratorios[i].toString());
        }
        for (Instructor instructor : this.myInstructores){
            System.out.println(instructor.getNombre());
        }
        for (Participante participante : this.myParticipantes){
            System.err.println(participante.getNombre());
        }
        */
        
    }
    
     private void crearEspacioMemoria(){
        this.myLaboratorios = new Laboratorio[5];
        this.myRecursos = new ArrayList<>();
        this.myCursos = new ArrayList<>();
        this.myParticipantes = new HashSet<>();
        this.myInstructores = new HashSet<>();
        this.mySolicitudes = new ArrayList<>();
    }
     private void crearCursoPruebaInformes() {
        this.registrarCurso(
        "Desarrollo de Aplicaciones IoT",
        "L04 - INTERNET DE LAS COSAS",
        "C005",
        "1000000004 - steve",
        "20",
        "08:00",
        "10:00",
        "15/12/2026",
        "19/12/2026",
        "GENERAL",
        "UFPS",
        "INTERNET DE LAS COSAS"
        );
    }
    private void crearCursoBase(){
        this.registrarCurso("Farmeo Aura", "L01 - DRONES", "C001", "1000000000 - carlos", "10"
                , "10:00", "12:00", "12/12/2026", "12/12/2026", "GENERAL", "UFPS", "DRONES");
        this.inscribirAlCurso("C001 - Farmeo Aura", "2000000000");
    }  
    private void crearCursoBase2(){
        this.registrarCurso("Prototipado 3D", "L03 - IMPRESION 3D", "C002", "1000000001 - pepe", "12"
                , "14:00", "16:00", "15/12/2026", "15/12/2026", "GENERAL", "UFPS", "IMPRESION 3D");
        this.inscribirAlCurso("C002 - Prototipado 3D", "2000000001");
    }
        private void crearCursoEnCertificacion(){
        this.registrarCurso("Sensores Inteligentes", "L04 - INTERNET DE LAS COSAS", "C003", "1000000002 - fabian", "20"
                , "08:00", "10:00", "10/11/2026", "20/11/2026", "GENERAL", "UFPS", "INTERNET DE LAS COSAS");
        this.inscribirNuevoOExistente("C003 - Sensores Inteligentes", "2000000050", "general", "N/A", "Ninguna",
                "Mauricio Pena", "3156000050", "mauricio.pena@gmail.com");
        this.AgregarRecurso("IO-01 - Kit Arduino", 10, "C003 - Sensores Inteligentes");
        this.AgregarRecurso("IO-02 - Kit de sensores", 10, "C003 - Sensores Inteligentes");
        this.restarRecurso("IO-01 - Kit Arduino", "C003 - Sensores Inteligentes", 9, 1, 0);
        this.restarRecurso("IO-02 - Kit de sensores", "C003 - Sensores Inteligentes", 10, 0, 0);
    }
        private void crearCursoCerrar(){
        this.registrarCurso("Realidad Aumentada Aplicada", "L02 - REALIDAD AUMENTADA", "C004", "1000000003 - fabiana", "18"
                , "14:00", "16:00", "01/11/2026", "08/11/2026", "GENERAL", "UFPS", "REALIDAD AUMENTADA");
        this.inscribirAlCurso("C004 - Realidad Aumentada Aplicada", "2000000002");
        this.inscribirAlCurso("C004 - Realidad Aumentada Aplicada", "2000000003");
        this.inscribirAlCurso("C004 - Realidad Aumentada Aplicada", "2000000004");
        this.inscribirAlCurso("C004 - Realidad Aumentada Aplicada", "2000000005");
        this.inscribirAlCurso("C004 - Realidad Aumentada Aplicada", "2000000006");
        this.AgregarRecurso("RA-01 - Visor de realidad aumentada", 5, "C004 - Realidad Aumentada Aplicada");
        this.AgregarRecurso("RA-02 - Tablet de apoyo", 5, "C004 - Realidad Aumentada Aplicada");
        this.restarRecurso("RA-01 - Visor de realidad aumentada", "C004 - Realidad Aumentada Aplicada", 5, 0, 0);
        this.restarRecurso("RA-02 - Tablet de apoyo", "C004 - Realidad Aumentada Aplicada", 4, 0, 1);
    }
    private void crearUsuariosBase(){
        // INSTRUCTORES
        myInstructores.add(new Instructor(new ArrayList<>(), null, "1000000000", "carlos", "335412", "carlos@s.com", "INSTRUCTOR"));
        myInstructores.add(new Instructor(new ArrayList<>(), null, "1000000001", "pepe", "313231", "pepe@a.com", "INSTRUCTOR"));
        myInstructores.add(new Instructor(new ArrayList<>(), null, "1000000002", "fabian", "576764", "fabian@s.com", "INSTRUCTOR"));
        myInstructores.add(new Instructor(new ArrayList<>(), null, "1000000003", "fabiana", "5484864", "fabiana@s.com", "INSTRUCTOR"));
        myInstructores.add(new Instructor(new ArrayList<>(), null, "1000000004", "steve", "58646544", "steve@s.com", "INSTRUCTOR"));
        
        // ESTUDIANTES UFPS
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000000", "Laura Gomez", "3101000000", "laura.gomez@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000001", "Andres Rojas", "3101000001", "andres.rojas@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000002", "Camila Torres", "3101000002", "camila.torres@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000003", "Julian Pabon", "3101000003", "julian.pabon@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000004", "Valentina Ortiz", "3101000004", "valentina.ortiz@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000005", "Sebastian Mora", "3101000005", "sebastian.mora@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000006", "Daniela Suarez", "3101000006", "daniela.suarez@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000007", "Mateo Cardenas", "3101000007", "mateo.cardenas@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "vulnerable", "2000000008", "Paula Villamizar", "3101000008", "paula.villamizar@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "vulnerable", "2000000009", "Santiago Leal", "3101000009", "santiago.leal@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000010", "Isabella Cely", "3101000010", "isabella.cely@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000011", "Nicolas Duarte", "3101000011", "nicolas.duarte@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000012", "Mariana Chacon", "3101000012", "mariana.chacon@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000013", "David Barrera", "3101000013", "david.barrera@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "vulnerable", "2000000014", "Sofia Hernandez", "3101000014", "sofia.hernandez@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000015", "Felipe Ramirez", "3101000015", "felipe.ramirez@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000016", "Juliana Prada", "3101000016", "juliana.prada@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000017", "Esteban Contreras", "3101000017", "esteban.contreras@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "general", "2000000018", "Karen Salazar", "3101000018", "karen.salazar@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("ESTUDIANTE_UFPS", "UFPS", "vulnerable", "2000000019", "Brayan Medina", "3101000019", "brayan.medina@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));

        // DOCENTES UFPS
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000020", "Martha Lizcano", "3112000020", "martha.lizcano@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000021", "Ricardo Navarro", "3112000021", "ricardo.navarro@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000022", "Claudia Bautista", "3112000022", "claudia.bautista@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000023", "Jorge Pineda", "3112000023", "jorge.pineda@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000024", "Liliana Quintero", "3112000024", "liliana.quintero@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000025", "Hector Montañez", "3112000025", "hector.montanez@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000026", "Patricia Jaimes", "3112000026", "patricia.jaimes@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("DOCENTE_UFPS", "UFPS", "general", "2000000027", "Oscar Villabona", "3112000027", "oscar.villabona@ufps.edu.co", null, "PARTICIPANTE", new ArrayList<>()));

        // PARTICIPANTES EXTERNOS - GENERAL
        myParticipantes.add(new Participante("N/A", "Ninguna", "general", "2000000028", "Diana Carrillo", "3123000028", "diana.carrillo@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Ninguna", "general", "2000000029", "Wilson Ascanio", "3123000029", "wilson.ascanio@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Colegio San José", "general", "2000000030", "Natalia Peñaranda", "3123000030", "natalia.penaranda@hotmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Colegio Sagrado Corazon", "general", "2000000031", "Alejandro Becerra", "3123000031", "alejandro.becerra@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Ninguna", "general", "2000000032", "Yesenia Arevalo", "3123000032", "yesenia.arevalo@outlook.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Ninguna", "general", "2000000033", "Cristian Lozano", "3123000033", "cristian.lozano@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "SENA", "general", "2000000034", "Angie Sanchez", "3123000034", "angie.sanchez@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "SENA", "general", "2000000035", "Fabio Mendoza", "3123000035", "fabio.mendoza@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));

        // PARTICIPANTES EXTERNOS - VULNERABLE
        myParticipantes.add(new Participante("N/A", "Fundacion Esperanza", "vulnerable", "2000000036", "Rosa Maldonado", "3134000036", "rosa.maldonado@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Fundacion Esperanza", "vulnerable", "2000000037", "Jhon Parada", "3134000037", "jhon.parada@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Ninguna", "vulnerable", "2000000038", "Luz Marina Ortega", "3134000038", "luz.ortega@hotmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Asociacion Victimas Norte", "vulnerable", "2000000039", "Edwin Rincon", "3134000039", "edwin.rincon@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Ninguna", "vulnerable", "2000000040", "Yuliana Quiroz", "3134000040", "yuliana.quiroz@gmail.com", null, "PARTICIPANTE", new ArrayList<>()));

        // PARTICIPANTES EXTERNOS - EMPRESARIAL
        myParticipantes.add(new Participante("N/A", "Tecnoredes SAS", "empresarial", "2000000041", "Gustavo Arias", "3145000041", "gustavo.arias@tecnoredes.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Tecnoredes SAS", "empresarial", "2000000042", "Marcela Duran", "3145000042", "marcela.duran@tecnoredes.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Agroindustrias del Norte", "empresarial", "2000000043", "Hernan Villamil", "3145000043", "hernan.villamil@agronorte.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Cucuta Digital SAS", "empresarial", "2000000044", "Tatiana Florez", "3145000044", "tatiana.florez@cucutadigital.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Cucuta Digital SAS", "empresarial", "2000000045", "Rafael Ibarra", "3145000045", "rafael.ibarra@cucutadigital.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Constructora Frontera", "empresarial", "2000000046", "Adriana Gelves", "3145000046", "adriana.gelves@frontera.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Constructora Frontera", "empresarial", "2000000047", "Leonardo Caceres", "3145000047", "leonardo.caceres@frontera.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Inversiones Pamplonita", "empresarial", "2000000048", "Gloria Estupiñan", "3145000048", "gloria.estupinan@pamplonita.com", null, "PARTICIPANTE", new ArrayList<>()));
        myParticipantes.add(new Participante("N/A", "Inversiones Pamplonita", "empresarial", "2000000049", "Camilo Ropero", "3145000049", "camilo.ropero@pamplonita.com", null, "PARTICIPANTE", new ArrayList<>()));
        
        //esto fue hecho con ia, no quiero escribir 50 distintos participantes - fabian
        // idiota - samuel
    }
    
    private void crearInventario(){
/* 0 */        myRecursos.add(new Recurso("DR-01", "Drone de formacion", "EQUIPO", new int[] {6, 0, 6, 0, 0}, 1500000, "DISPONIBLE", 6));
/* 1 */        myRecursos.add(new Recurso("DR-02", "Control remoto", "EQUIPO", new int[] {6, 0, 6, 0 ,0}, 450000, "DISPONIBLE", 6));
/* 2 */        myRecursos.add(new Recurso("DR-03", "Bateria recargable", "EQUIPO", new int[] {12, 0, 12, 0, 0}, 350000, "DISPONIBLE", 12));
/* 3 */        myRecursos.add(new Recurso("RA-01", "Visor de realidad aumentada", "EQUIPO", new int[] {10, 0, 10, 0, 0}, 1800000, "DISPONIBLE", 10));
/* 4 */        myRecursos.add(new Recurso("RA-02", "Tablet de apoyo", "EQUIPO", new int[] {10, 0, 10, 0, 0}, 900000, "DISPONIBLE", 10));
/* 5 */        myRecursos.add(new Recurso("I3-01", "Impresora 3D", "EQUIPO", new int[] {6, 0, 6, 0, 0}, 2800000, "DISPONIBLE", 6));
/* 6 */        myRecursos.add(new Recurso("I3-02", "Filamento PLA (unidad academica)", "MATERIAL", new int[] {20, 0, 20, 0, 0}, 90000, "DISPONIBLE", 20));
/* 7 */        myRecursos.add(new Recurso("IO-01", "Kit Arduino", "Equipo", new int[] {20, 0, 20, 0, 0}, 180000, "DISPONIBLE", 20));
/* 8 */        myRecursos.add(new Recurso("IO-02", "Kit de sensores", "EQUIPO", new int[] {20, 0, 20, 0, 0}, 120000, "DISPONIBLE", 20));
/* 9 */        myRecursos.add(new Recurso("IO-03", "Protoboard", "EQUIPO", new int[] {20, 0, 20, 0, 0}, 30000, "DISPONIBLE", 20));
/* 10 */       myRecursos.add(new Recurso("CD-01", "Camara digital", "EQUIPO", new int[] {6, 0, 6, 0, 0}, 3200000, "DISPONIBLE", 6));
/* 11 */       myRecursos.add(new Recurso("CD-02", "Microfono inalambrico", "EQUIPO", new int[] {8, 0, 8 , 0, 0}, 650000, "DISPONIBLE", 8));
/* 12 */       myRecursos.add(new Recurso("CD-03", "Kit de iluminacion LED", "EQUIPO", new int[] {6, 0, 6, 0 , 0}, 750000, "DISPONIBLE", 6));
/* 13 */       myRecursos.add(new Recurso("CD-04", "Tripode para camara", "EQUIPO", new int[] {6, 0, 6, 0, 0}, 280000, "DISPONIBLE", 6));
/* 14 */       myRecursos.add(new Recurso("CD-05", "Tableta digitalizadora", "EQUIPO", new int[] {10, 0, 10, 0 ,0}, 550000, "DISPONIBLE", 10));
    }
    
    private void crearLaboratorio(){
        ArrayList<Recurso> L01 = new ArrayList<>();
        L01.add(myRecursos.get(0));
        L01.add(myRecursos.get(1));
        L01.add(myRecursos.get(2));
        this.myLaboratorios[0] = new Laboratorio("L01", "DRS", "DRONES", 20, "DISPONIBLE", L01, new ArrayList<>());
        ArrayList<Recurso> L02 = new ArrayList<>();
        L02.add(myRecursos.get(3));
        L02.add(myRecursos.get(4));
        this.myLaboratorios[1] = new Laboratorio("L02", "VR", "REALIDAD AUMENTADA", 18, "DISPONIBLE", L02, new ArrayList<>());
        ArrayList<Recurso> L03 = new ArrayList<>();
        L03.add(myRecursos.get(5));
        L03.add(myRecursos.get(6));
        this.myLaboratorios[2] = new Laboratorio("L03", "3D", "IMPRESION 3D", 15, "DISPONIBLE", L03, new ArrayList<>());
        ArrayList<Recurso> L04 = new ArrayList<>();
        L04.add(myRecursos.get(7));
        L04.add(myRecursos.get(8));
        L04.add(myRecursos.get(9));
        this.myLaboratorios[3] = new Laboratorio("L04", "IOT", "INTERNET DE LAS COSAS", 24, "DISPONIBLE", L04, new ArrayList<>());
        ArrayList<Recurso> L05 = new ArrayList<>();
        L05.add(myRecursos.get(10));
        L05.add(myRecursos.get(11));
        L05.add(myRecursos.get(12));
        L05.add(myRecursos.get(13));
        L05.add(myRecursos.get(14));
        this.myLaboratorios[4] = new Laboratorio("L05", "CD", "CONTENIDOS DIGITALES", 20, "DISPONIBLE", L05, new ArrayList<>());
    }
    
    public String [] listarLaboratorios(){
        String [] lab = new String[5];
        for(int i = 0; i < this.myLaboratorios.length; i++){
            if(this.myLaboratorios[i].getEstado().equals("DISPONIBLE")){
                lab[i] = this.myLaboratorios[i].getCodigo() + " - " + this.myLaboratorios[i].getTipoLaboratorio();
            }
        }
        return lab;
    }
    public String [] listarLaboratoriosT(){
        String [] lab = new String[5];
        for(int i = 0; i < this.myLaboratorios.length; i++){
                lab[i] = this.myLaboratorios[i].getCodigo() + " - " + this.myLaboratorios[i].getTipoLaboratorio();
        }
        return lab;
    }
    
    public TreeSet<String> listarInstructores(){
        TreeSet<String> ins = new TreeSet<>();
        for(Instructor instructor : this.myInstructores){
            ins.add(instructor.getIdentificacion() + " - " + instructor.getNombre());
        }
        return ins;
    }
    
    public int listarCursos(){
        int cursos = 0;
        for(Curso curso : this.myCursos){
            cursos++;
        }
        return cursos;
    }
    
    public ArrayList<String> ListarRecursos(String RecursoCurso){
        ArrayList<String> rec = new ArrayList<>();
        Curso curso = this.buscarCurso(RecursoCurso.split("-")[0].trim());
        for (Recurso recurso : curso.getLaboratorio().getMyRecursosLab()){ 
            if (recurso.getCantidadDisponible() > 0) {
                rec.add(recurso.getRecursoId() + " - " + recurso.getDescripcion());
            }
        }
        return rec;
    }
    
    public ArrayList<String> listarRecursosCurso(String id){
        ArrayList<String> rec = new ArrayList<>();
        Curso curso = this.buscarCurso(id.split("-")[0].trim());
        for (MaterialSolicitado mat : curso.getMyMaterialSolicitado()){
            rec.add(mat.getRecursoCurso().getRecursoId() + " - " + mat.getRecursoCurso().getDescripcion());
        }
        return rec;
    }
    
    public ArrayList<String> listarCursosActivosConCupo(){
        ArrayList<String> lista = new ArrayList<>();
        for(Curso curso : this.myCursos){
            if(curso.getCupo() > 0 && curso.getEstado().equals("PROGRAMADO")){
                lista.add(curso.getCodigo() + " - " + curso.getNombreCurso());               
            }
        }
        return lista;
    }
    public ArrayList<String> listarCursosProgramados() {
        ArrayList<String> listaP = new ArrayList<>();

        for (Curso curso : this.myCursos) {
            if (curso.getEstado().equals("PROGRAMADO")) {
                listaP.add(curso.getCodigo() + " - " + curso.getNombreCurso());
            }
        }
        return listaP;
    }
    
    public ArrayList<String> listarCursosCertifi() {
        ArrayList<String> listaP = new ArrayList<>();

        for (Curso curso : this.myCursos) {
            if (curso.getEstado().equals("EN CERTIFICACION")) {
                listaP.add(curso.getCodigo() + " - " + curso.getNombreCurso());
            }
        }
        return listaP;
    }
    
    public ArrayList<String> listarCursosIniciados() {
        ArrayList<String> listaP = new ArrayList<>();
        for (Curso curso : this.myCursos) {
            if (curso.getEstado().equals("EN_FORMACION")) {
                listaP.add(curso.getCodigo() + " - " + curso.getNombreCurso());
            }
        }
        return listaP;
    }
     public ArrayList<String> listarCursosTotales() {
        ArrayList<String> listaP = new ArrayList<>();
        for (Curso curso : this.myCursos) {
                listaP.add(curso.getCodigo() + " - " + curso.getNombreCurso());          
        }
        return listaP;
    }
    
    
    public String buscarDatosCF(String fin){
       Curso curso = this.buscarCurso(fin.split("-")[0].trim());
       boolean Asignados = false;

       Laboratorio lab = curso.getLaboratorio();
       Instructor ins = curso.getInstructor();

       curso.setEstado("EN_FORMACION");
       String resultado = "INICIO DE CURSO: " + curso.getCodigo() + " - " + curso.getNombreCurso() + "\n"
               + "Instructor: " + ins.getNombre() + "\n"   + "RECURSOS ENTREGADOS" + "\n";

       for (Recurso recurso : lab.getMyRecursosLab()) {
           int entregados = recurso.getCantidades()[1];
           if (entregados > 0) {
               resultado += recurso.getDescripcion() + ": " + entregados + "\n";
               Asignados = true;        
           }
       }
       if(Asignados == false){
       return "NO SE PUDO INICIAR, NO HAY RECURSOS";
       }

       resultado += "Curso: " + curso.getEstado() + "\n"
               + "Laboratorio " + lab.getCodigo() + ": " + "OCUPADO";

       return resultado;
   }
 
    public String buscarDatosC(String itemCurso, String estado){
        if (itemCurso == null || !itemCurso.contains("-")){
            return "SELECCIONE UN CURSO";
        }
        Curso curso = this.buscarCurso(itemCurso.split("-")[0].trim());
        if (curso == null){
            return "CURSO NO ENCONTRADO";
        }
        if (!curso.getEstado().equals(estado)){
            return "EL CURSO NO ESTA " + estado + "ESTADO: (" + curso.getEstado() + ")";
        }
        Laboratorio lab = curso.getLaboratorio();
        Instructor ins = curso.getInstructor();
        
        if (curso.getEstado().equals("FINALIZADO")){    
            String cad = "";
            int certificadosT = 0;
            float porcentaje = 0;
            int noCertificados = 0;

            for(SolicitudInscripcion mySolicitud: this.mySolicitudes){
                Curso forr = mySolicitud.getCursoFormacion();
                if(forr.getCodigo().equals(curso.getCodigo())){
                    boolean certificado = mySolicitud.isCertificado();
                    String causa = mySolicitud.getCausaNoCertificado();
                    ArrayList<String> notas = new ArrayList<>();
                    if(certificado){
                        certificadosT++;
                    }
                    String cert = certificado ? "CERTIFICADO": "NO CERTIFICADO";
                    notas.add(mySolicitud.getParticipante().getIdentificacion() 
                            + " - " + mySolicitud.getParticipante().getNombre() + " - " +  cert + " - " + causa);
                    
                    for(String mad: notas){
                        cad += mad + "\n";
                    }
                    porcentaje = certificadosT / notas.size() * 100;
                    noCertificados = notas.size()-certificadosT;
                }

             }
            return  "INICIO DE CURSO: " + curso.getCodigo() + " - " + curso.getNombreCurso() + "\n" +
             "Instructor: " + ins.getNombre() + "\n" +
             "Laboratorio: " + lab.getCodigo() + " - " + lab.getNombre() + "\n" +
             "Area tecnologica: " + curso.getAreaTecnologica() + "\n" +
             "Fecha: " + curso.getFechaInicio() + " al " + curso.getFechaFin() + "\n" +
             "Horario: " + curso.getHoraInicio() + " - " + curso.getHoraFin() + "\n" +
             "Cupo: " + curso.getCupo() + "\n" + 
             "Estado del curso: " + curso.getEstado() + "\n" + 
             "Participantes: " + "\n" + cad + "\n" +
             "Participantes Certificados: " + certificadosT + " | " + "Participantes no certificados: " + noCertificados + "\n" + 
             "Porcentaje certificados: " + porcentaje + "%";
            
        }

        return "INICIO DE CURSO: " + curso.getCodigo() + " - " + curso.getNombreCurso() + "\n" +
             "Instructor: " + ins.getNombre() + "\n" +
             "Laboratorio: " + lab.getCodigo() + " - " + lab.getNombre() + "\n" +
             "Area tecnologica: " + curso.getAreaTecnologica() + "\n" +
             "Fecha: " + curso.getFechaInicio() + " al " + curso.getFechaFin() + "\n" +
             "Horario: " + curso.getHoraInicio() + " - " + curso.getHoraFin() + "\n" +
             "Cupo: " + curso.getCupo() + "\n" + 
             "Estado del curso: " + curso.getEstado();
    }
    public String buscarDatosG(String id){
        Curso curso = this.buscarCurso(id.split("-")[0].trim());
        if(curso.getEstado().equals("PROGRAMADO")){
            return this.buscarDatosC(id, "PROGRAMADO");
        }
        if(curso.getEstado().equals("EN_FORMACION")){
            return this.buscarDatosC(id, "EN_FORMACION");
        }
        if(curso.getEstado().equals("EN CERTIFICACION")){
            return this.buscarDatosC(id, "EN CERTIFICACION");
        }
        if(curso.getEstado().equals("FINALIZADO")){
            return this.buscarDatosC(id, "FINALIZADO");
        }
        return "creaste un curso sin estado, impresionante";
    }
    
    private Laboratorio buscarLab(String cod){
        for (int i = 0; i < this.myLaboratorios.length; i++){
            if (this.myLaboratorios[i] != null && this.myLaboratorios[i].getCodigo().equals(cod)){
                return this.myLaboratorios[i];
            }
        }
        return null;
    }

    private Instructor buscarIns(String id){
        for (Instructor instructor : this.myInstructores){
            if (instructor.getIdentificacion().equals(id)){
                return instructor;
            }
        }
        return null;
    }
    private Recurso buscarRecurso(String id, boolean donde){
        
        if (donde){
            for(Recurso Recurso : this.myRecursos){
                if(Recurso.getRecursoId().equals(id)){
                    return Recurso;
                }
            }
        } else {
            for(Laboratorio lab : this.myLaboratorios){
                for(Recurso recurso : lab.getMyRecursosLab()){
                    if(recurso.getRecursoId().equals(id)){
                        return recurso;
                    }
                }
            }
        }       
        return null;
    }
    
    private Participante buscarParticipante(String id){
        for (Participante participante : this.myParticipantes){
            if (participante.getIdentificacion().equals(id)){
                return participante;
            }
        }
        return null;
    }
    
    public boolean buscarParticipanteId(String id){
        Participante existente = this.buscarParticipante(id);
        if(existente != null){
            return true;
        }
        return false;
    }
    
    public ArrayList<String> buscarParticipanteCurso(String idCurso){
        ArrayList<String> lista = new ArrayList<>();
        String codigo = idCurso.split(" - ")[0].trim();
        for (SolicitudInscripcion solicitud : this.mySolicitudes){
            if (solicitud.getCursoFormacion().getCodigo().equals(codigo)){
                Participante p = solicitud.getParticipante();
                lista.add(p.getIdentificacion() + " - " + p.getNombre());
            }
        }
        return lista;
    }
    
    private Curso buscarCurso(String codigo){
        for (Curso curso : this.myCursos){
            if (curso.getCodigo().equals(codigo)){
                return curso;
            }
        }
        return null;
    }
    
    private void crearMaterialSoli(Recurso recurso, int cantidadEntregada, int cantidadB, int cantidadD, int cantidadP, Curso curso){
        curso.getMyMaterialSolicitado().add(new MaterialSolicitado(recurso, cantidadEntregada, cantidadB, cantidadD, cantidadP));
    }
  
    public String AgregarRecurso(String recursoSeleccionado, int cantidad, String id){
        String codigo = recursoSeleccionado.split(" - ")[0].trim();
        Curso curso = this.buscarCurso(id.split(" - ")[0].trim());
        Recurso recurso = this.buscarRecurso(codigo, false);
        
        if (cantidad > recurso.getCantidadDisponible()) {
            return "NO HAY SUFICIENTES RECURSOS DISPONIBLES";
        }

        int[] cantidades = recurso.getCantidades();
        cantidades[1] += cantidad;
        cantidades[2] -= cantidad;
        recurso.setCantidades(cantidades);
        recurso.setCantidadDisponible(recurso.getCantidadDisponible() - cantidad);
        this.crearMaterialSoli(recurso, cantidad, cantidad, 0, 0, curso);

        return "RECURSO AGREGADO CORRECTAMENTE";
    }
    
    public boolean sumaCantidades(String[] cantidades, String recursoid, String cursoid){
        Curso curso = this.buscarCurso(cursoid.split(" - ")[0].trim());
        String codigo = recursoid.split(" - ")[0].trim();
        int suma = Integer.parseInt(cantidades[0].trim())
             + Integer.parseInt(cantidades[1].trim())
             + Integer.parseInt(cantidades[2].trim());
         int entregada = 0;
        boolean encontrado = false;
        for (MaterialSolicitado mat : curso.getMyMaterialSolicitado()) {
            if (mat.getRecursoCurso().getRecursoId().equals(codigo)) {
               entregada += mat.getCantidadEntregada();
             encontrado = true;
            }
        }
        return encontrado && entregada == suma; 
    }
    
    private double costoDaño(Recurso recurso, int cantidadD){
        return recurso.getValorUnitario() * cantidadD * 0.3;
    }

    private double costoPerdida(Recurso recurso, int cantidadP){
        return recurso.getValorUnitario() * cantidadP;
    }

    public double costoAfectacion(String recursoSeleccionado, int cantidadD, int cantidadP){
        Recurso recurso = this.buscarRecurso(recursoSeleccionado.split(" - ")[0].trim(), false);
        return this.costoDaño(recurso, cantidadD) + this.costoPerdida(recurso, cantidadP);
    }

    public String restarRecurso(String recursoSeleccionado, String id, int cantidadB, int cantidadD, int cantidadP){
        String codigo = recursoSeleccionado.split(" - ")[0].trim();
        Recurso recurso = this.buscarRecurso(codigo, false);
        Curso curso = this.buscarCurso(id.split(" - ")[0].trim());      
        for(MaterialSolicitado mat : curso.getMyMaterialSolicitado()){
            if (mat.getRecursoCurso().getRecursoId().equals(recurso.getRecursoId())){
                mat.setCantidadB(cantidadB);
                mat.setCantidadD(cantidadD);
                mat.setCantidadP(cantidadP);
            }           
        }
        int[] c = recurso.getCantidades();
        int entregados = cantidadB + cantidadD + cantidadP;
        c[0] -= cantidadP;
        c[1] -= entregados;
        c[2] += cantidadB;
        c[3] += cantidadD;
        c[4] += cantidadP;
        recurso.setCantidades(c);
        recurso.setCantidadDisponible(recurso.getCantidadDisponible() + cantidadB);

        String salida = "Laboratorio: " + curso.getLaboratorio().getCodigo() + " - " + curso.getLaboratorio().getTipoLaboratorio() + "\n" +
                recurso.getDescripcion() + "\n"
                + "Entregados: " + entregados + " | Bien: " + cantidadB
                + " | Dañados: " + cantidadD + " | Perdidos: " + cantidadP + "\n";

        if (cantidadD > 0) {
            salida += "Costo estimado daño: $" + Math.round(this.costoDaño(recurso, cantidadD)) + "\n";
        }
        if (cantidadP > 0) {
            salida += "Valor pérdida: $" + Math.round(this.costoPerdida(recurso, cantidadP)) + "\n";
        }
        curso.setEstado("EN CERTIFICACION");
        curso.getLaboratorio().getHorario().removeIf(h -> h[4].equals(curso.getCodigo()));
        return salida;
    }
    
    public String[] inscribirCertificados(ArrayList<String> listaCertificados, String id, ArrayList<String[]> notas){
        String [] datos = new String [5];
        Curso crs;
        int inscritos = 0;
        int certificados = 0;
        int nocertificados = 0;
        double porcentaje;
        crs = this.buscarCurso(id.split(" - ")[0].trim());
        for (String certificado : listaCertificados){
            inscritos++;
            for (SolicitudInscripcion solicitudParticipante : this.mySolicitudes){
                if(solicitudParticipante.getCursoFormacion().getCodigo().equals(id.split(" - ")[0].trim())){
                    if (certificado.split(" - ")[1].trim().equals("CERTIFICADO")){
                        solicitudParticipante.setCertificado(true);
                        certificados++;
                    } else {
                        solicitudParticipante.setCertificado(false);
                        nocertificados++;
                    }
                }
            }
        }
        for (String[] nota : notas){
            for (SolicitudInscripcion solicitudParticipante : this.mySolicitudes){
                if(solicitudParticipante.getParticipante().getIdentificacion().equals(nota[0].split(" - ")[0].trim())){
                    solicitudParticipante.setNotaFinal(Float.parseFloat(nota[1]));
                    solicitudParticipante.setPorcentajeAsistencia(Float.parseFloat(nota[2]));
                }              
            }
        }
        porcentaje = (inscritos == 0) ? 0 : (certificados * 100.0) / inscritos;
        datos[0] = crs.getCodigo() + " - " + crs.getNombreCurso();
        datos[1] = String.valueOf(inscritos);
        datos[2] = String.valueOf(certificados);
        datos[3] = String.valueOf(nocertificados);
        datos[4] = String.format("%.1f%%", porcentaje);
        crs.setEstado("FINALIZADO");
        return datos;
    }

    public String registrarParticipante(String poblacion, String comunidad, String organizacion,
                                        String nombre, String telefono, String correo, String id){
        Participante existente = this.buscarParticipante(id);
        if (existente != null){
            existente.setGrupoPoblacional(poblacion);
            existente.setComunidadUFPS(comunidad);
            existente.setOrganizacion(organizacion);
            return "PARTICIPANTE ACTUALIZADO";
        }
        this.myParticipantes.add(new Participante(comunidad, organizacion, poblacion, id, nombre,
                telefono, correo, null, "PARTICIPANTE", new ArrayList<>()));
        return "PARTICIPANTE REGISTRADO";
    }
    
 
    public String[] inscribirNuevoOExistente(String cursoAplicado, String id, String poblacion,
                                            String comunidad, String organizacion, String nombre, String telefono, String correo){
        Curso curso = this.buscarCurso(cursoAplicado.split("-")[0].trim());
        if (curso == null){
            return new String[]{"CURSO NO ENCONTRADO", "0"};
        }
        if (this.buscarParticipante(id) == null){
            if (!poblacion.equalsIgnoreCase(curso.getPoblacionObjetivo())){
                return new String[]{"EL PARTICIPANTE NO SE ENCUENTRA DENTRO DE LA POBLACION OBJETIVO DEL CURSO", "0"};
            }
            return new String[]{this.registrarParticipante(poblacion, comunidad, organizacion, nombre, telefono, correo, id) + "\n" + 
                this.inscribirAlCurso(cursoAplicado, id), "1"};
        }
        if (!poblacion.equalsIgnoreCase(curso.getPoblacionObjetivo())){
            return new String[]{"EL PARTICIPANTE NO SE ENCUENTRA DENTRO DE LA POBLACION OBJETIVO DEL CURSO", "0"};
        }
        return new String[]{this.inscribirAlCurso(cursoAplicado, id), "1"};
    }
    
    private boolean evitarMismoCurso(String codigoCurso, String id){
        Participante part = this.buscarParticipante(id);
        for (SolicitudInscripcion solicitud : this.mySolicitudes){
            if (solicitud.getCursoFormacion().getCodigo().equals(codigoCurso)){
                return true;
            }
        }
        return false;
    }
    
    public String inscribirAlCurso(String cursoAplicado, String id){
        Participante part = this.buscarParticipante(id);
        String fecha = LocalDate.now().format(F_FECHA); 
        Curso curso = this.buscarCurso(cursoAplicado.split("-")[0].trim());
        int capacidadLab = curso.getLaboratorio().getCapMaxima();
        String codigo = String.format("I-%03d", this.mySolicitudes.size() + 1);
        if (this.evitarMismoCurso(curso.getCodigo(), id)){
            return "EL PARTICIPANTE YA SE ENCUENTRA EN EL CURSO";
        }
        SolicitudInscripcion solicitud = new SolicitudInscripcion(codigo, fecha, part, curso, 0, 0, "PROGRAMADO", false, "");
        this.mySolicitudes.add(solicitud);
        curso.setCupo(curso.getCupo() - 1);
        solicitud.setCursoFormacion(curso);
        return "INSCRIPCION EXITOSA" + "\n" +
                "Inscripcion: " + codigo + "\n" +
                "Participante: " + part.getIdentificacion() + " - " + part.getNombre() + "\n" + 
                "Vinculacion: " + part.getOrganizacion() + "\n" +
                "Curso: " + curso.getCodigo() + " - " + curso.getNombreCurso() + "\n" +
                "Estado: INSCRITO" + "\n" +
                "Cupos Disponibles: " + String.valueOf(curso.getCupo());
    }
    
    private String hayCupo(String cupo, Laboratorio lab){
        int cupoNum;        
        try {
            cupoNum = Integer.parseInt(cupo.trim());
        } catch (NumberFormatException e){
            return "EL CUPO DEBE SER UN NUMERO";
        }
        if (lab.getCapMaxima() < cupoNum){
            return "LA CANTIDAD DE PARTICIPANTES SUPERA EL CUPO DEL LABORATORIO";
        }
        return "";
    }
    
    private String labDisponible(Laboratorio lab, String area){
        if(!lab.getEstado().equals("DISPONIBLE") || !lab.getTipoLaboratorio().equals(area)){
            return "LABORATORIO NO DISPONIBLE O NO CONCUERDA CON EL AREA DEL CURSO";            
        }
        return "";
    }

    public String registrarCurso(String nombreC, String tipoLab, String codigo, String instructor,
                                 String cupo, String horaInicio, String horaFinal,
                                 String fechaInicio, String fechaFinal, String poblacion,
                                 String entidad, String area){

        Laboratorio lab = this.buscarLab(tipoLab.split("-")[0].trim());
        Instructor ins = this.buscarIns(instructor.split("-")[0].trim());

        if (!this.labDisponible(lab, area).isEmpty()){
            return this.labDisponible(lab, area);
        }
        if(!this.hayCupo(cupo, lab).isEmpty()){
            return this.hayCupo(cupo, lab);
        }        
        
        LocalDate fi, ff;
        LocalTime hi, hf;
        fi = LocalDate.parse(fechaInicio, F_FECHA);
        ff = LocalDate.parse(fechaFinal, F_FECHA);
        hi = LocalTime.parse(horaInicio, F_HORA);
        hf = LocalTime.parse(horaFinal, F_HORA);
        if (this.hayCruceLab(lab, fi, ff, hi, hf)){
            return "LAS HORAS O LAS FECHAS SE CRUZAN CON OTRO CURSO EN ESE LABORATORIO";
        }
        if (this.hayCruceInstructor(ins, fi, ff, hi, hf)){
            return "EL INSTRUCTOR YA TIENE UN CURSO EN ESE HORARIO";
        }
        
        Curso nuevo = new Curso(nombreC, lab, fechaInicio, fechaFinal, horaInicio, horaFinal,
                Integer.parseInt(cupo), poblacion, entidad, "PROGRAMADO", /*new ArrayList<>(),*/ null, codigo, area, ins, new ArrayList<>());
        lab.getHorario().add(new String[]{fechaInicio, fechaFinal, horaInicio, horaFinal, nuevo.getCodigo()});
        ins.getHorario().add(new String[]{fechaInicio, fechaFinal, horaInicio, horaFinal, nuevo.getCodigo()});
        this.myCursos.add(nuevo);
        return "CURSO PROGRAMADO" + "\n" +
                "Codigo: " + codigo + "\n" +
                "Nombre: " + nombreC + "\n" +
                "Laboratorio: " + tipoLab + "\n" + 
                "Instructor: " + instructor + "\n" +
                "Fecha: " + fechaInicio + " al " + fechaFinal + "\n" +
                "Horario: " + horaInicio + " - " + horaFinal + "\n" +
                "Cupo maximo: " + cupo + "\n" +
                "Poblacion objetivo: " + poblacion + "\n" +
                "Estado: PROGRAMADO";
    }
    
    public boolean horarioDisponible(String horaInicio, String horaFinal, String fechaInicio, String fechaFinal, String laboratorio){
        Laboratorio lab = this.buscarLab(laboratorio.split("-")[0].trim());
        if (lab == null){
            return false;
        }
        LocalDate fi = LocalDate.parse(fechaInicio, F_FECHA);
        LocalDate ff = LocalDate.parse(fechaFinal, F_FECHA);
        LocalTime hi = LocalTime.parse(horaInicio, F_HORA);
        LocalTime hf = LocalTime.parse(horaFinal, F_HORA);
        for (String[] h : lab.getHorario()){
            LocalDate lfi = LocalDate.parse(h[0], F_FECHA);
            LocalDate lff = LocalDate.parse(h[1], F_FECHA);
            LocalTime lhi = LocalTime.parse(h[2], F_HORA);
            LocalTime lhf = LocalTime.parse(h[3], F_HORA);
            boolean fechasSeCruzan = !fi.isAfter(lff) && !ff.isBefore(lfi);
            boolean horasSeCruzan = hi.isBefore(lhf) && hf.isAfter(lhi);
            if (fechasSeCruzan && horasSeCruzan){
                return false;
            }
        }
        return true;
    }
    
    public boolean horarioDisponibleIns(String horaInicio, String horaFinal, String fechaInicio, String fechaFinal, String instructor){
        Instructor ins = this.buscarIns(instructor.split(" - ")[0].trim());
        if (ins == null){
            return false;
        }
        LocalDate fi = LocalDate.parse(fechaInicio, F_FECHA);
        LocalDate ff = LocalDate.parse(fechaFinal, F_FECHA);
        LocalTime hi = LocalTime.parse(horaInicio, F_HORA);
        LocalTime hf = LocalTime.parse(horaFinal, F_HORA);
        for (String[] h : ins.getHorario()){
            LocalDate lfi = LocalDate.parse(h[0], F_FECHA);
            LocalDate lff = LocalDate.parse(h[1], F_FECHA);
            LocalTime lhi = LocalTime.parse(h[2], F_HORA);
            LocalTime lhf = LocalTime.parse(h[3], F_HORA);
            boolean fechasSeCruzan = !fi.isAfter(lff) && !ff.isBefore(lfi);
            boolean horasSeCruzan = hi.isBefore(lhf) && hf.isAfter(lhi);
            if (fechasSeCruzan && horasSeCruzan){
                return false;
            }
        }
        return true;
    }
    // a partir de aqui para abajo, es mejor no tocar nada, funciona pero no sabemos como, es mejor que asi se quede
     private boolean seCruzan(Curso c, LocalDate fi, LocalDate ff, LocalTime hi, LocalTime hf){
        LocalDate cfi = LocalDate.parse(c.getFechaInicio(), F_FECHA);
        LocalDate cff = LocalDate.parse(c.getFechaFin(), F_FECHA);
        LocalTime chi = LocalTime.parse(c.getHoraInicio(), F_HORA);
        LocalTime chf = LocalTime.parse(c.getHoraFin(), F_HORA);

        boolean fechasSeCruzan = !fi.isAfter(cff) && !ff.isBefore(cfi);
        boolean horasSeCruzan = hi.isBefore(chf) && hf.isAfter(chi);
        return fechasSeCruzan && horasSeCruzan;
    }

    private boolean hayCruceLab(Laboratorio lab, LocalDate fi, LocalDate ff, LocalTime hi, LocalTime hf){
        for (Curso c : this.myCursos){
            if (c.getLaboratorio() != null
                    && c.getLaboratorio().getCodigo().equals(lab.getCodigo())
                    && seCruzan(c, fi, ff, hi, hf)){
                return true;
            }
        }
        return false;
    }

    private boolean hayCruceInstructor(Instructor ins, LocalDate fi, LocalDate ff, LocalTime hi, LocalTime hf){
        for (Curso c : this.myCursos){
            if (c.getInstructor() != null
                    && c.getInstructor().getIdentificacion().equals(ins.getIdentificacion())
                    && seCruzan(c, fi, ff, hi, hf)){
                return true;
            }
        }
        return false;
    }
    
    public boolean validarId(String id){
        for (Participante participante : this.myParticipantes){
            if(participante.getIdentificacion().equals(id)){
                return true;
            }
        }
        return false;
    }
    
    public String informeInventario(String id) {

    String codigo = id.split("-")[0].trim();
    Laboratorio lab = this.buscarLab(codigo);

    String cad = "";
    int total = 0;
    int totalDañados = 0;
    int totalPerdidos = 0;
    int conteo = 0;
    int totalEn = 0;
    double valorAfectaciones = 0;
    cad += "INVENTARIO - LABORATORIO " + lab.getCodigo() + "\n";

    for (Recurso recurso : lab.getMyRecursosLab()) {
        int[] Recurso = recurso.getCantidades();
        total += Recurso[2];
        totalDañados += Recurso[3];
        conteo += totalDañados;
        totalPerdidos += Recurso[4];
        totalEn += Recurso[1];
        double valorDaño = recurso.getValorUnitario() * totalDañados * 0.3;
        double valorPerdida = recurso.getValorUnitario() * totalPerdidos;
        valorAfectaciones += valorDaño + valorPerdida;

        cad += recurso.getRecursoId() + " | "
                + recurso.getDescripcion()
                + " | Disponibles: " + total
                + " | En uso: " + totalEn
                + " | Dañados: " + totalDañados  
                + " | Perdidos: " + totalPerdidos + "\n";
    }

    cad += "Total recursos dañados: " + conteo + "\n" +
             "Costo total afectaciones: " + valorAfectaciones + "$";       
    return cad;
    }
    
    public String informeConsolidados(){
        ArrayList<String> listaCursos = new ArrayList<>();
        ArrayList<String[]> labMayor  = new ArrayList<>();
        String[] laboratorioMayor = new String[2]; 
        int numMayor = 0;
        float valorPerdidas = 0;
        for (Laboratorio lab : this.myLaboratorios){
            labMayor.add(new String[]{lab.getCodigo() + " - " + lab.getTipoLaboratorio() + ": ", "0"});
        }
        for (Curso curso : this.myCursos){
            Laboratorio lab = curso.getLaboratorio();
            listaCursos.add(curso.getCodigo() + " - " + curso.getNombreCurso() + " | Estado: " + curso.getEstado());
            for (String[] numLab : labMayor){
                if (numLab[0].split(" - ")[0].trim().equals(lab.getCodigo())){
                    numLab[1] = String.valueOf(Integer.parseInt(numLab[1]) + 1);
                }
            }
            for (String[] listaLabs : labMayor){
                if(Integer.parseInt(listaLabs[1]) > numMayor){
                    numMayor = Integer.parseInt(listaLabs[1]);
                    laboratorioMayor[0] = listaLabs[0];
                    laboratorioMayor[1] = listaLabs[1];
                }
            }
        }
        String cad = "";
        for (String listar : listaCursos){
            cad += listar + "\n";
        }
        cad += "Laboratorio con mayor cantidad de cursos: " + laboratorioMayor[0] + laboratorioMayor[1] + "\n";
        for (Laboratorio lab : this.myLaboratorios){
            for (Recurso recurso : lab.getMyRecursosLab()){
                int[] c = recurso.getCantidades();
                valorPerdidas += this.costoAfectacion(recurso.getRecursoId() + " - " + recurso.getDescripcion(), c[3], c[4]);
            }
        }
        cad += "Valor de las perdidas: " + String.valueOf(valorPerdidas) + "$ \n";
        return cad;
    }

    public Laboratorio[] getMyLaboratorios() {
        return myLaboratorios;
    }

    public ArrayList<Recurso> getMyRecursos() {
        return myRecursos;
    }

    public ArrayList<Curso> getMyCursos() {
        return myCursos;
    }

    public HashSet<Instructor> getMyInstructores() {
        return myInstructores;
    }

    public HashSet<Participante> getMyParticipantes() {
        return myParticipantes;
    }

    public void setMyLaboratorios(Laboratorio[] myLaboratorios) {
        this.myLaboratorios = myLaboratorios;
    }

    public void setMyRecursos(ArrayList<Recurso> myRecursos) {
        this.myRecursos = myRecursos;
    }

    public void setMyCursos(ArrayList<Curso> myCursos) {
        this.myCursos = myCursos;
    }

    public void setMyInstructores(HashSet<Instructor> myInstructores) {
        this.myInstructores = myInstructores;
    }

    public void setMyParticipantes(HashSet<Participante> myParticipantes) {
        this.myParticipantes = myParticipantes;
    }
    
}