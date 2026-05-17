import java.util.ArrayList;
import br.com.raoni.desafiomusical.Musicas;

public class Main{
    static void main(String[] args) {
        System.out.println("Hello World!!");

        int age = 17;
        String name;
        name = "Raoni";
        String text;
        text = """
                Oi, prazer em conhecer!!
                Meu nome é %s.
                Eu tenho %d anos
                """.formatted(name, age);
        System.out.println(text);

        //coverter graus Celsius para Fahrenheit
        double degreesCelsius = 16.9;
        double degreesFahrenheit = (degreesCelsius * 1.8) + 32;

        System.out.printf("""
                A temperatura em graus Celsius é: %.2f
                A temperatura em graus Fahrenheit é: %.2f
                %n""", degreesCelsius, degreesFahrenheit);

        int intFahrenheit = (int) degreesFahrenheit;

        System.out.println(intFahrenheit);
        
        ArrayList<Musicas> listaDeMusicas = new ArrayList<>();

    }
}