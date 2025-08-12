package modularizaçao;

import java.util.Scanner;
import java.util.Random;

public class SenhaJogo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();

		int[] senha = new int[4];
		int[] tentativas = new int[4];

		System.out.println("Jogo da Senha");
		System.out.println("Descubra a senha dos 4 números entre 1 e 6. ");
		System.out.println("Você tem apenas 10 tentativas. \n");

		randSenha(senha, rand);

		for (int i = 0; i < 4; i++) {
			System.out.print(senha[i] + " ");
		}
		for (int rodada = 1; rodada <= 10; rodada++) {
			System.out.println("\nTentativa " + rodada);

			for (int i = 0; i < 4; i++) {
				System.out.print("Número posição " + (i + 1) + ": ");
				tentativas[i] = sc.nextInt();

				if (tentativas[i] < 1 || tentativas[i] > 6) {
					System.out.print("Numero inválido. Digite um número de 1 a 6: ");
					tentativas[i] = sc.nextInt();
				}
			}

			int acertos = contAcertos(senha, tentativas);
			int numIguais = contIguais(senha, tentativas);
			int deslocados = numIguais - acertos;

			System.out.println("\nPosição certa: " + acertos);
			System.out.println("Número certo no lugar errado: " + deslocados);

			if (acertos == 4) {
				System.out.println("\nParabéns! Você decobriu qual era a senha!");
				sc.close();
				return;
			}
		}
		System.out.print("\nVocê perdeu! A senha era: ");

		for (int i = 0; i < 4; i++) {
			System.out.print(senha[i] + " ");
		}
		System.out.println();
		sc.close();
	}

	public static void randSenha(int[] senha, Random rand) {
		for (int i = 0; i < 4; i++) {
			senha[i] = rand.nextInt(6) + 1;
		}
	}

	public static int contAcertos(int[] senha, int[] tentativa) {
		int acertos = 0;

		for (int i = 0; i < 4; i++) {
			if (senha[i] == tentativa[i]) {
				acertos++;
			}
		}
		return acertos;
	}

	public static int contIguais(int[] senha, int[] tentativa) {
		int iguais = 0;
		int contSenha;
		int contTentativa;

		for (int n = 1; n <= 6; n++) {
			contSenha = 0;
			contTentativa = 0;
			for (int i = 0; i < 4; i++) {
				if (senha[i] == n)
					contSenha++;
				if (tentativa[i] == n)
					contTentativa++;
			}
			if (contSenha < contTentativa) {
				iguais = iguais + contSenha;
			} else {
				iguais = iguais + contTentativa;
			}
		}
		return iguais;
	}
}