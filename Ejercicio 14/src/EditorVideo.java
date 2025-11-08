public class EditorVideo {
    public Render exportar(String formato, Proyecto proyecto) {
        Render render = new Render(formato, proyecto);
        System.out.println("Exportado proyecto " + proyecto.getNombre() + " en formato " + formato);
        return render;
    }
}