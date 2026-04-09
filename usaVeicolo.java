import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class usaVeicolo
{
	public static void main(String[] args)
	{
		// PUNTO 1
		ArrayList<Veicolo> concessionaria = new ArrayList<>();
		Scanner input = new Scanner(System.in);
		
		int n, i = 0;
		
		do
		{
			System.out.print("Inserire il numero di veicoli presenti nella concessionaria: ");
			n = Integer.parseInt(input.nextLine());
			if(n < 1)
			{
				System.out.println("Errore: inserire un valore intero positivo.");
			}
		} while(n < 1);
		
		String modello, targa, alimentazione;
		int numeroPosti;
		double prezzo;
		
		for(i = 0; i < n; i++)
		{
			System.out.println("\nInserimento delle specifiche del " + (i+1) + "° veicolo:");
			do
			{
				System.out.print("Modello: ");
				modello = input.nextLine();
				if(modello.isEmpty())
				{
					System.out.println("Errore: inserire un valore valido.");
				}
			} while(modello.isEmpty());
			
			do
			{
				System.out.print("Targa: ");
				targa = input.nextLine().toUpperCase();
				if(targa.isEmpty())
				{
					System.out.println("Errore: inserire un valore valido.");
				}
			} while(targa.isEmpty());
			
			do
			{
				System.out.print("Alimentazione: ");
				alimentazione = input.nextLine().toLowerCase();
				if(alimentazione.isEmpty())
				{
					System.out.println("Errore: inserire un valore valido.");
				}
			} while(alimentazione.isEmpty());
			
			do
			{
				System.out.print("Numero posti: ");
				numeroPosti = Integer.parseInt(input.nextLine());
				if(numeroPosti < 1)
				{
					System.out.println("Errore: inserire un valore valido.");
				}
			} while(numeroPosti < 1);
			
			do
			{
				System.out.print("Prezzo: ");
				prezzo = Double.parseDouble(input.nextLine());
				if(prezzo <= 0)
				{
					System.out.println("Errore: inserire un valore valido.");
				}
			} while(prezzo <= 0);
			
			concessionaria.add(new Veicolo(modello, targa, alimentazione, numeroPosti, prezzo));
		}
		
		// PUNTO 2
		System.out.println();
		String nuovoModello = "Fiat Pandina";
		for(Veicolo v : concessionaria)
		{
			if(v.getModello().equalsIgnoreCase("Fiat Panda"))
			{
				v.setModello(nuovoModello);
			}
		}
		System.out.println("Tutti i veicoli di modello \"Fiat Panda\" sono stati modificati in \"" + nuovoModello + "\".");
		
		// PUNTO 3
		System.out.println();
		boolean modificato;
		for(Veicolo v : concessionaria)
		{
			if(v.getNumeroPosti() < 8)
			{
				modificato = v.aumentaPrezzo();
				if(modificato)
				{
					System.out.print("Il prezzo del veicolo \"" + v.getModello() + "\" è stato aumentato a " + String.format("%.2f", v.getPrezzo()) + "€.");
				}
			}
		}
		
		// PUNTO 4
		double sconto;
		System.out.println();
		do
		{
			System.out.print("Inserire una percentuale di sconto da applicare a tutti i veicoli: ");
			sconto = Double.parseDouble(input.nextLine());
			if(sconto < 0 || sconto > 100)
			{
				System.out.println("Errore: inserire un valore valido.");
			}
		} while(sconto < 0 || sconto > 100);
		
		double prezzoScontato;
		for(Veicolo v : concessionaria)
		{
			prezzoScontato = v.prezzoScontato(sconto);
			System.out.print("Il prezzo scontato del veicolo \"" + v.getModello() + "\" è " + String.format("%.2f", prezzoScontato) + "€.");
		}
		
		// PUNTO 5
		String cercaTarga;
		System.out.println();
		do
		{
			System.out.print("Inserire una targa da cercare: ");
			cercaTarga = input.nextLine().toUpperCase();
			if(cercaTarga.isEmpty())
			{
				System.out.println("Errore: inserire un valore valido.");
			}
			
		} while(cercaTarga.isEmpty());
		
		i = 0;
		boolean trovata = false;
		while(i < concessionaria.size() && !trovata)
		{
			if(concessionaria.get(i).getTarga().equals(cercaTarga))
			{
				trovata = true;
			}
			else
			{
				i++;
			}
		}
		
		if(trovata)
		{
			System.out.println("Veicolo presente nella concessionaria. Ecco le specifiche:");
			System.out.println("Modello: " + concessionaria.get(i).getModello() + ";");
			System.out.println("Alimentazione: " + concessionaria.get(i).getAlimentazione() + ";");
		}
		else
		{
			System.out.println("Veicolo non presente nella concessionaria.");
		}
		
		// PUNTO 6
		Collections.sort(concessionaria, new Comparator<Veicolo>()
		{
			public int compare(Veicolo veicolo1, Veicolo veicolo2)
			{
				return veicolo1.getTarga().compareTo(veicolo2.getTarga());
			}
		});
		
		i = 0;
		System.out.println("\nElenco dei veicoli in ordine di targa:");
		for(i = 0; i < concessionaria.size(); i++)
		{
			System.out.println((i+1) + ".\tModello: " + concessionaria.get(i).getModello());
			System.out.println("Targa: " + concessionaria.get(i).getTarga());
			System.out.println("Alimentazione: " + concessionaria.get(i).getAlimentazione());
			System.out.println("Numero Posti: " + concessionaria.get(i).getNumeroPosti());
			System.out.println("Prezzo: " + concessionaria.get(i).getPrezzo());
			System.out.println();
		}
	}
}