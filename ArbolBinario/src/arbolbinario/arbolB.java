package arbolbinario;

public class arbolB {

    public static void main(String[] args) {
        Familiar abueloP = new Familiar("Archie Dean Swift", 92, "Banquero", true, "Pensilvania, EE.UU.");
        Familiar abuelaP = new Familiar("Rose Baldi Douglas", 90, "Ama de casa", true, "Pensilvania, EE.UU.");
        Familiar abueloM = new Familiar("Robert Bruce Finlay", 95, "Ingeniero", true, "Singapur, EE.UU.");
        Familiar abuelaM = new Familiar("Marjorie Moe Finlay", 74, "Cantante de opera", true, "Puerto Rico");
        Familiar padre = new Familiar("Scott Kingsley Swift", 72, "Asesor financiero", false, "Pensilvania, EE.UU.");
        Familiar madre = new Familiar("Andrea Gardner Swift", 67, "Ama de casa y ex ejecutiva de marketing", false, "Pensilvania, EE.UU.");
        Familiar taylor = new Familiar("Taylor Alison Swift", 35, "Cantante y compositora", false, "Reading, Pensilvania, EE.UU.");
        Familiar hermano = new Familiar("Austin Swift", 33, "Actor y productor", false, "Pensilvania, EE.UU.");

        ArbolBinario<Familiar> arbolAbuelosP = new ArbolBinario<>(padre,
                new ArbolBinario<>(abueloP),
                new ArbolBinario<>(abuelaP));

        ArbolBinario<Familiar> arbolAbuelosM = new ArbolBinario<>(madre,
                new ArbolBinario<>(abueloM),
                new ArbolBinario<>(abuelaM));

        ArbolBinario<Familiar> arbolPadres = new ArbolBinario<>(taylor, arbolAbuelosP, arbolAbuelosM);
        
        ArbolBinario<Familiar> arbolHermano = new ArbolBinario<>(hermano);
        ArbolBinario<Familiar> arbolGenealogico = new ArbolBinario<>(taylor, arbolPadres, arbolHermano);

        System.out.println("\n Arbol Genealogico de Taylor Swift ");
        arbolGenealogico.imprimirArbol();

        System.out.println("");
        System.out.println("Recorrido InOrder ");
        for (Familiar f : arbolGenealogico.getInOrderIterator()) {
            System.out.println(f);
        }

        System.out.println("\nAltura del arbol: " + arbolGenealogico.getHeight());
        System.out.println("Numero de nodos: " + arbolGenealogico.getNumberNodes());

        // Buscar un familiar
        Familiar buscado = new Familiar("Andrea Gardner Swift", 0, "", false, "");
        System.out.println("\n Se encuentra " + buscado.getNombre() + "? " +
                (arbolGenealogico.buscar(buscado) ? "Si" : "No"));
    }
}
