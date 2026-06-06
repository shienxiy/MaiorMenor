public class MaiorMenor {

    private int[] array;
    private int maior;
    private int menor;

    public MaiorMenor(int[] array) {
        this.array = array;
        this.maior = array[0];
        this.menor = array[0];
        encontrarMaiorMenor();
    }

    private void encontrarMaiorMenor() {
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maior) {
                maior = array[i];
            }
            if (array[i] < menor) {
                menor = array[i];
            }
        }
    }

    public int getMaior() { return maior; }
    public int getMenor() { return menor; }

    public static void main(String[] args) {
        int[] numeros = {42, 7, 85, 3, 61, 19, 100, 34};

        MaiorMenor mm = new MaiorMenor(numeros);

        System.out.println("Maior: " + mm.getMaior());
        System.out.println("Menor: " + mm.getMenor());
    }
}
