public class Teste {
    public static void main(String[] args) {
        MinhaArrayList<String> lista = new MinhaArrayList<>();

        lista.add("Maçã");
        lista.add("Banana");
        lista.add("Laranja");

        System.out.println("Elemento na posição 1: " + lista.get(1));
        System.out.println("Tamanho da lista: " + lista.size());

        lista.remove(1);

        System.out.println("Depois de remover o índice 1:");
        System.out.println("Elemento na posição 1: " + lista.get(1));
        System.out.println("Tamanho da lista: " + lista.size());
    }
}
