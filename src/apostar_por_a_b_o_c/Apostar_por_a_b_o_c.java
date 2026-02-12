/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package apostar_por_a_b_o_c;
    
    import java.util.Random;
    import java.util.Scanner;

/**
 *
 * @author SigkillDan01
 */
public class Apostar_por_a_b_o_c {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        GeneradorDeNumerosAleatorios generador = new GeneradorDeNumerosAleatorios(2+1);
		EntradaDeTeclado entrada = new EntradaDeTeclado();
		Marcador marcador = new Marcador();
		char otraVez;
		int numA, numB, numC;
		char apuesta;
		do{
			numA = generador.getNumeroAleatorio();
			numB = generador.getNumeroAleatorio();
                        numC = generador.getNumeroAleatorio();
			while(numA == numB) {
				numA = generador.getNumeroAleatorio();
			}
                        while(numA == numC) {
				numA = generador.getNumeroAleatorio1();
			}
                        while(numB == numA) {
                                numB = generador.getNumeroAleatorio();
			}
                        while(numB == numC) {
                                numB = generador.getNumeroAleatorio2();
			}
                        while(numC == numA) {
                                numC = generador.getNumeroAleatorio1();
			}
                        while(numC == numB) {
                                numC = generador.getNumeroAleatorio2();
                        }
                        
			//System.out.println(numA + "; " + numB + "; " + numC); 	
			System.out.print("¿Apuestas por A,B O C? ");
			apuesta = entrada.getChar();
			while(apuesta != 'a' && apuesta != 'A' && apuesta != 'b' && apuesta != 'B'  && apuesta != 'c' && apuesta != 'C') {
				System.out.println(numA + "; " +numB + "; " + numC); 	
				System.out.print("Apuesta erronea, apueste otra vez!!!.\n¿Apuestas por A, B o C? ");
				apuesta = entrada.getChar();
			}			
			System.out.print("A saca un " + numA + " y B saca un " + numB + " y C saca un " + numC);
			if((numA > numB && (apuesta == 'A' || apuesta == 'a')) ||
					(numB > numA && (apuesta == 'B' || apuesta == 'b')) ||
                                               (numA > numC && (apuesta == 'A' || apuesta == 'a'))||
                                                    (numC > numA && (apuesta == 'C' || apuesta == 'c'))||
                                                        (numB > numC && (apuesta == 'B' || apuesta == 'b'))||
                                                            (numC > numB && (apuesta == 'C' || apuesta == 'c'))) {
				marcador.addAcierto();
				System.out.print("\tHAS GANADO!!!\n");
			} else {
				marcador.addError();
				System.out.print("\tHAS PERDIDO!!!\n");
			}
			marcador.addPartida();
			System.out.println("Llevas " + marcador.getPartidas() + " partidas. Has ganado " +
					marcador.getAciertos() + " y perdido " + marcador.getErrores() + ".");
			System.out.println("¿Quieres apostar otra vez? (S/N): ");
			otraVez = entrada.getChar();
		} while(otraVez == 's' || otraVez == 'S');
		
		System.out.println("Adiós");
    }

    private static class GeneradorDeNumerosAleatorios {

        private Random rnd;
	private int limiteRango1;
	private int limiteRango2;
	private int limiteRango3;
	public GeneradorDeNumerosAleatorios() {
		rnd = new Random();
		this.limiteRango1 = 0;
		this.limiteRango2 = 0;
                this.limiteRango3 = 0;
	}
	
	public GeneradorDeNumerosAleatorios(int limiteRango1) {
		rnd = new Random();
		this.limiteRango1 = limiteRango1;
		this.limiteRango2 = 0;
                this.limiteRango3 = 0;
	}
        
	
	public GeneradorDeNumerosAleatorios(int limiteRango1, int limiteRango2, int limiteRango3) {
		rnd = new Random();
		this.limiteRango1 = limiteRango1;
		this.limiteRango2 = limiteRango2;
                this.limiteRango3 = limiteRango3;
	}
	
	public void setLimiteRango1(int limiteRango1) {
		this.limiteRango1 = limiteRango1;
	}
	
	public void setLimiteRango2(int limiteRango2) {
		this.limiteRango2 = limiteRango2;
	}
        
        public void setLimiteRango3(int limiteRango3) {
		this.limiteRango3 = limiteRango3;
	}
	
	public int getLimiteRango1() {
		return limiteRango1;
	}
	
	public int getLimiteRango2() {
		return limiteRango2;
	}
	
        public int getLimiteRango3() {
		return limiteRango3;
	}
        
	public int getNumeroAleatorio() {	
		if(limiteRango1 < limiteRango2) {
			return rnd.nextInt(limiteRango2 - limiteRango1 + 1) + limiteRango1;
		} else {
			return rnd.nextInt(limiteRango1 - limiteRango2 + 1) + limiteRango2;
		}     
        }
        public int getNumeroAleatorio1() {	
		if(limiteRango1 < limiteRango3) {
			return rnd.nextInt(limiteRango3 - limiteRango1 + 1) + limiteRango1;
		} else {
			return rnd.nextInt(limiteRango1 - limiteRango3 + 1) + limiteRango3;
                }
        }
        public int getNumeroAleatorio2() {	
		if(limiteRango2 < limiteRango3) {
			return rnd.nextInt(limiteRango3 - limiteRango2 + 1) + limiteRango2;
		} else {
			return rnd.nextInt(limiteRango2 - limiteRango3 + 1) + limiteRango3;
                }
        }
        
     }
    
    private static class EntradaDeTeclado {

        Scanner entradaDeTeclado;
    public EntradaDeTeclado ()  {
        entradaDeTeclado = new Scanner(System.in);
    }
 
    public String getString () {
    	return entradaDeTeclado.nextLine();
    }
   
    public int getInt() {
    	return Integer.parseInt(entradaDeTeclado.nextLine());
    }
   
    public double getDouble() {
    	return Double.parseDouble(entradaDeTeclado.nextLine());
    }
   
    public char getChar() {
    	String entrada = entradaDeTeclado.nextLine();
    	if(entrada.equals("")){
    		return ' ';
    	} else {
    		return entrada.charAt(0);
    	}
        }
    }

    private static class Marcador {

        private int aciertos;
	private int errores;
	private int numPartidas;
	
	public Marcador() {
		aciertos = 0;
		errores = 0;
		numPartidas = 0;
	}
	
	public void setAciertos(int aciertos) {
		this.aciertos = aciertos;
	}
	
	public void setErrores(int errores) {
		this.errores = errores;
	}
	
	public void setNumPartidas(int numPartidas) {
		this.numPartidas = numPartidas;
	}
	
	public int getAciertos() {
		return aciertos;
	}
	
	public int getErrores() {
		return errores;
	}
	
	public int getPartidas() {
		return numPartidas;
	}
	
	public void addAcierto() {
		aciertos++;
	}
	
	public void addError() {
		errores++;
	}
	
	public void addPartida() {
		numPartidas++;
        }
    }
}