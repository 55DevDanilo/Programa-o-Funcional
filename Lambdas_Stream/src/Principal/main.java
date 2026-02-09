package Principal;
//Atividades geradas no ChatGPT para aplicação do conteúdo aprendido sobre lambdas e streans

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//*********************Nível 1 *********************
//Dada a lista List<Integer> nums = Arrays.asList(10, 3, 7, 1, 9);
// Filtre números maiores que 5.
		List<Integer> nums = Arrays.asList(10, 3, 7, 1, 9);
		Stream<Integer> st1 = nums.stream().filter(x -> x > 5).sorted();
		System.out.println("Números maiores que 5: ");
		st1.forEach(System.out::println);
		System.out.println("__________________________ ");

		// Transforme uma lista de palavras em seus tamanhos:"java", "python", "go" → 4,
		// 6, 2
		List<String> palavras = Arrays.asList("Ruby","Python","Java","Go");
		List<Integer> tamanho = palavras.stream().map(String::length).collect(Collectors.toList());
		
		System.out.printf("O tamanho de cada de cada palavra respectivamente");
		System.out.println(palavras); 
		tamanho.forEach(System.out::println);
		
		System.out.println("__________________________ ");
		
		//Converta uma lista de nomes para minúscula.
		
		List<String> conv = Arrays.asList("Ruby","Python","Java","Go");
		Stream<String> conV = conv.stream().map(String::toUpperCase);
		
		System.out.printf("O tamanho de cada de cada palavra respectivamente");
		System.out.println(conv); 
		conV.forEach(System.out::println);
		
		System.out.println("__________________________ ");
		
		//*********************Fim do nível 1 *********************

	}

}
