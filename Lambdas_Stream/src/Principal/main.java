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

	}

}
