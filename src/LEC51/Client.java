package LEC51;

public class Client {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		GRAPH g =  new GRAPH(7);
		g.addedge(1, 2, 2);
		g.addedge(1, 3, 10);
		g.addedge(2, 4, 6);
		g.addedge(3, 4, 7);
		g.addedge(2, 5, 3);
		g.addedge(5, 6, 4);
		g.addedge(5, 7, 6);
		g.addedge(6, 7, 2);
		
		g.display();
		
		System.out.println(g.hasedge(3, 7));
	}

}
