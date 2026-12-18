import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import javax.swing.*;
// FOURNI : ne pas modifier. Coordonnées du monde : 900 x 500, y vers le haut.
public class Rendu extends JPanel {
    private final int mode;
    public Rendu(int mode) { this.mode=mode; }
    private void texte(Graphics2D g,String s,int x,int y) { g.setColor(Color.WHITE); g.drawString(s,x,y); }
    private void courbe(Graphics2D g, ArrayList<Double> a, Color c, int base) {
        g.setColor(c); g.setStroke(new BasicStroke(2));
        for(int i=1;i<a.size();i++) g.draw(new Line2D.Double(30+840.0*(i-1)/Math.max(1,a.size()-1),base-a.get(i-1),30+840.0*i/Math.max(1,a.size()-1),base-a.get(i)));
    }
    private ArrayList<Double> exemple() { return new ArrayList<>(Arrays.asList(10.,70.,20.,95.,35.,80.,10.)); }
    private void terrain(Graphics2D g, ArrayList<Point> a, Color c) {
        if(a.isEmpty()) return;
        Path2D p=new Path2D.Double(); p.moveTo(a.get(0).x,500);
        for(Point v:a) p.lineTo(v.x,500-v.y);
        p.lineTo(a.get(a.size()-1).x,500); p.closePath(); g.setColor(c); g.fill(p);
    }
    private void structure(Graphics2D g,Arbre a) {
        if(a==null)return; segment(g,a.valeur); structure(g,a.gauche); structure(g,a.droite);
    }
    private void segment(Graphics2D g,Segment s) {
        g.draw(new Line2D.Double(s.debut.x,500-s.debut.y,s.fin.x,500-s.fin.y));
    }
    private void arbre(Graphics2D g,Arbre a,boolean diagnostic) {
        g.setColor(new Color(110,75,65)); g.setStroke(new BasicStroke(3));
        if(diagnostic) { g.setColor(new Color(120,130,145)); structure(g,a); }
        g.setColor(new Color(215,160,100));
        for(Segment s:Fonctions.getBranches(a)) segment(g,s);
        g.setColor(new Color(117,220,150,210));
        for(Point p:Fonctions.getFeuilles(a)) g.fill(new Ellipse2D.Double(p.x-5,500-p.y-5,10,10));
    }
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics); Graphics2D g=(Graphics2D)graphics.create();
        g.scale(getWidth()/900.0,getHeight()/500.0); g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setPaint(new GradientPaint(0,0,new Color(22,31,61),0,500,new Color(195,112,115))); g.fillRect(0,0,900,500);
        g.setFont(new Font("SansSerif",Font.PLAIN,15));
        try {
            if(mode==0) {
                texte(g,"Terme arithmétique : "+Fonctions.termeArithmetique(10,4,10)+" | Terme géométrique : "+Fonctions.termeGeometrique(10,1.2,10),20,30);
                courbe(g,Fonctions.suiteArithmetique(10,4,40),Color.CYAN,450);
                courbe(g,Fonctions.suiteGeometrique(10,1.08,40),Color.ORANGE,450);
            } else if(mode==1) {
                ArrayList<Double> a=exemple();
                texte(g,"Original (gris), somme (cyan), produit (orange), inverse (rose), concaténation (vert), lissage (blanc)",20,25);
                texte(g,"Maximum : "+Fonctions.maximum(a)+" | Moyenne : "+Fonctions.moyenne(a),20,50);
                courbe(g,a,Color.LIGHT_GRAY,450); courbe(g,Fonctions.additionner(a,a),Color.CYAN,450);
                courbe(g,Fonctions.multiplier(a,1.5),Color.ORANGE,450); courbe(g,Fonctions.inverser(a),Color.PINK,450);
                courbe(g,Fonctions.concatener(a,a),Color.GREEN,300); courbe(g,Fonctions.lisser(a),Color.WHITE,450);
            } else if(mode==3) {
                Arbre a=Fonctions.genererArbre(new Point(450,45),110,90,6); arbre(g,a,true);
                texte(g,"Hauteur : "+Fonctions.hauteur(a)+" | Branches : "+Fonctions.nombreNoeuds(a),20,30);
                texte(g,"Gris : structure brute | Doré : liste de branches | Vert : feuilles",20,55);
            } else {
                g.setColor(new Color(255,215,155)); g.fillOval(680,65,90,90);
                ArrayList<Point> fond=Fonctions.genererRelief(new Point(0,230),new Point(900,240),7,100);
                ArrayList<Point> sol=Fonctions.genererRelief(new Point(0,110),new Point(900,120),7,45);
                terrain(g,fond,new Color(87,87,132)); terrain(g,sol,new Color(37,76,79));
                if(mode==2) {
                    Point m=Fonctions.milieu(new Point(100,300),new Point(800,300));
                    if(m!=null) { g.setColor(Color.YELLOW); g.fillOval((int)m.x-5,(int)(500-m.y)-5,10,10); Point t=Fonctions.translation(m,0,50); if(t!=null) g.fillOval((int)t.x-5,(int)(500-t.y)-5,10,10); }
                    texte(g,"Relief : "+sol.size()+" points",20,30);
                } else {
                    ArrayList<Point> zones=Fonctions.filtrerAltitude(sol,40,170);
                    g.setColor(new Color(140,200,130)); for(Point p:zones) g.fillOval((int)p.x-2,(int)(500-p.y)-2,4,4);
                    for(Arbre a:Fonctions.genererForet(zones,7)) arbre(g,a,false);
                    texte(g,"Procedural World",20,30);
                }
            }
        } catch(RuntimeException e) { texte(g,"Fonction à compléter ou à corriger : "+e.getClass().getSimpleName(),20,80); }
        g.dispose();
    }
}
