import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;
import java.util.Collections;
import java.io.IOException;

public class Main {

	static Path saveFolder = Paths.get("saves");
	static Path saveFile = saveFolder.resolve("save file.txt");
	static String[] charInfo = {
		"name", "class", "origin"
	};

	//____________________________________________________________

	public static void main(String[] args){
		verifySaveFolder();
		verifySaveFile();
		createChar();
		writeSaveFile();
	}

	//____________________________________________________________

	private static void verifySaveFolder(){

		System.out.println("\n\n> Iniciando Etapa 1: Verificando pasta [saves].");

		try{
			if(Files.notExists(saveFolder)){
				System.out.println("- Pasta [saves] será criada.");
				Files.createDirectories(saveFolder);
			}else{
				System.out.println("- Pasta [saves] já existe.");
			}
		}catch(IOException folderError){
			System.err.println("Erro na etapa 1: "+folderError.getMessage());
		}
	}

	//____________________________________________________________


	private static void verifySaveFile(){

		System.out.println("\n\n> Iniciando Etapa 2: Verificando arquivo [save file.txt].");

		try{
			if(Files.notExists(saveFile)){
				System.out.println("- Arquivo [save file.txt] será criado.");
				Files.createFile(saveFile);
			}else{
				System.out.println("- Arquivo [save file.txt] já existe.");
			}
		}catch(IOException fileError){
			System.err.println("Erro na etapa 2: "+fileError.getMessage());
		}
	}

	//____________________________________________________________

	private static void createChar(){
		System.out.println("\n\n> Iniciando Etapa 3: Criando personagem.");
		Scanner scanner = new Scanner(System.in);

		System.out.print("- Nome do personagem: ");
		String nameChar = scanner.nextLine();
		System.out.print("- Classe do personagem: ");
		String classChar = scanner.nextLine();
		System.out.print("- Origem do personagem: ");
		String originChar = scanner.nextLine();
		scanner.close();

		charInfo[0] = nameChar;
		charInfo[1] = classChar;
		charInfo[2] = originChar;
	}

	//____________________________________________________________

	private static void writeSaveFile(){

		System.out.println("\n\n> Iniciando Etapa 4: Salvando dados.");
		String info = "Personagem: "+charInfo[0]+"\nClasse: "+charInfo[1]+"\nOrigem: "+charInfo[2];

		try{
			Files.write(saveFile, Collections.singletonList(info));
			System.out.println("- Os dados foram salvos.");
		}catch(IOException writeError){
			System.err.println("Erro na etapa 4: "+writeError.getMessage());
		}
	}

	//____________________________________________________________

}//class Main