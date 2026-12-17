package backend;

import java.lang.System;
import java.sql.*;

import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.io.DataOutputStream;
import java.io.DataInputStream;

//La communication client serveur se base sur des chaines de caracters ecrite par le client decrivant sa requete
//Les donne sont envoye dans l'ordre des entite du MCD

public class server{

    public static void main(){

        try{

            ServerSocket gestionnaire_connexion = new ServerSocket();
            gestionnaire_connexion.bind(new InetSocketAddress("127.0.0.1", 7272));
            Socket point_communication = gestionnaire_connexion.accept();


            DataInputStream in = new DataInputStream(point_communication.getInputStream());
            DataOutputStream out = new DataOutputStream(point_communication.getOutputStream());

            String requete = in.readUTF();

            while(!requete.equals("DECONNEXION")){

                if(requete.equals("CONNEXION")){

                    String nom_utilisateur = in.readUTF();
                    String mot_de_passe = in.readUTF();

                    if(mot_de_passe.equals("Refuse")){

                        out.writeByte(0);

                    }
                    else{
                        //Connexion reussite
                        out.writeByte(1);

                    }

                }

                if(requete.equals("OBTENIR_LISTE_DOCUMENTS")){

                    byte type = in.readByte();
                    byte statut = in.readByte();

                    long client = in.readLong();

                    long date_debut = in.readLong();
                    long date_fin = in.readLong();

                    out.writeByte(1);
                    out.writeShort(4);
                    out.writeUTF("a20");
                    out.writeUTF("b20");
                    out.writeUTF("c30");
                    out.writeUTF("f40");

                }

                if(requete.equals("SUPPRIMER_DOCUMENT")){

                    long id_document = in.readLong();

                    out.writeByte(1);

                }

                if(requete.equals("MODIFIER_DOCUMENT")){

                    long id_document = in.readLong();
                    String numero_attribue_document = in.readUTF();
                    byte genre_document = in.readByte();
                    byte statut_document = in.readByte();
                    byte taux_remise = in.readByte();
                    long remise = in.readLong();
                    boolean exonere = in.readBoolean();
                    String raison = in.readUTF();

                    short nombre_nouvelles_sections = in.readShort();
                    for(short section = 0; section < nombre_nouvelles_sections; section++){

                        short numero_section = in.readShort();
                        String titre_section = in.readUTF();

                        short nombre_lignes = in.readShort();
                        for(short ligne = 0; ligne < nombre_lignes; ligne++){

                            short numero_ligne = in.readShort();
                            String libelle_ligne = in.readUTF();

                            short quantite = in.readShort();
                            short nombre_jours = in.readShort();
                            short nombre_personnes = in.readShort();
                            long prix = in.readLong();

                        }

                    }

                    short nombre_sections_modifiees = in.readShort();
                    for(short section = 0; section < nombre_sections_modifiees; section++){

                        short numero_attribue_section_modifiee = in.readShort();
                        String titre_section = in.readUTF();

                        short nombre_lignes_inserees = in.readShort();
                        for(int ligne_inseree = 0; ligne_inseree < nombre_lignes_inserees; ligne_inseree++){

                            short index_ligne = in.readShort();
                            String libelle_ligne = in.readUTF();

                            short quantite = in.readShort();
                            short nombre_jours = in.readShort();
                            short nombre_personnes = in.readShort();
                            long prix = in.readLong();

                        }

                        short nombre_lignes_modifiees = in.readShort();
                        for(int ligne_modifiee = 0; ligne_modifiee < nombre_lignes_modifiees; ligne_modifiee++){

                            short index_ligne = in.readShort();
                            String libelle_ligne = in.readUTF();

                            short quantite = in.readShort();
                            short nombre_jours = in.readShort();
                            short nombre_personnes = in.readShort();

                            long prix = in.readLong();

                        }

                        short nombre_lignes_supprimees = in.readShort();
                        for(int ligne_supprimee = 0; ligne_supprimee < nombre_lignes_supprimees; ligne_supprimee++){

                            short index_ligne_a_supprimer = in.readShort();

                        }

                    }

                    short nombre_sections_supprimees = in.readShort();
                    for(int section_supprimee = 0; section_supprimee < nombre_sections_supprimees; section_supprimee++){

                        short index_section_a_supprimer = 0;

                    }

                    out.writeByte(1);

                }


                if(requete.equals("CREER_ARTICLE")){

                    String nom_article = in.readUTF();
                    Byte genre_article = in.readByte();
                    long prix = in.readLong();
                    long unite_article = in.readLong();
                    long famille = in.readLong();

                    out.writeByte(1);

                }

                if(requete.equals("SUPPRIMER_ARTICLE")){

                    long id_article = in.readLong();

                    out.writeByte(1);

                }

                if(requete.equals("MODIFIER_ARTICLE")){

                    long id_article = in.readLong();

                    String nom_article = in.readUTF();
                    byte genre_article = in.readByte();
                    long prix = in.readLong();
                    long unite_article = in.readLong();
                    long famille = in.readLong();

                    out.writeByte(1);

                }

                if(requete.equals("OBTENIR_ARTICLE")){

                    long id_article = in.readLong();


                    out.writeByte(1);

                    out.writeLong(id_article);
                    out.writeUTF("Pantallon Gucci");
                    out.writeByte(0);
                    out.writeLong(7000);
                    out.writeLong(0);
                    out.writeLong(0);

                }

                if(requete.equals("OBTENIR_LISTE_ARTICLES")){

                    long famille = in.readLong();

                    out.writeByte(1);

                    out.writeLong(3);
                    out.writeUTF("Pantallon Gucci");
                    out.writeUTF("Chaussette Gucci");
                    out.writeUTF("Cullote Gucci");

                }

                if(requete.equals("OBTENIR_LISTE_CLIENTS")){

                    byte type_recherche = in.readByte();
                    if(type_recherche == 0){
                        //Filtre par nom

                        in.readUTF();

                    }
                    else if(type_recherche == 1){

                        //Filtre par type

                        in.readByte();

                    }
                    else if(type_recherche == 2){

                        //Filtre par code
                        in.readLong();

                    }

                }

                requete = in.readUTF();

            }

            System.out.printf("Au revoir. Passez une excellente journee !\n");


        }catch(IOException e){

            System.out.printf("Une erreur s'est produite pendant la communication : %s\n", e.getMessage());

        }

    }

}
