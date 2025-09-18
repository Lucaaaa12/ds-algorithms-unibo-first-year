package algorithm.graph.traversal;

import datastructure.graph.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;

/**
 * Implementation of the DFS traversal for graphs containing generic data. Returns an ArrayList of VisitedVertex<D>
 * @param <D> type of the data object in the graph vertexes
 */
public class DFS<D> implements Traversal<D> {
	
	private int time;
	private ArrayList<VisitedVertex<D>> l;
	private Map<Vertex<D>, Boolean> visited;
		
	/**
   	 * Constructs a DFS object exposing the visit method
	 */	
	public DFS() {
		// empty on purpose because there is nothing to initialize
	}
		
	/**
	 * Performs a visit of a passed graph and returns tha ArrayList with the visited vertexes
	 * created as objects of type VisitedVertexDFS<D>
	 * @param graph the graph to visit
	 * @param source the initial source vertex (irrelevant in case of DFS)
	 * @return the ArrayList with the visited vertexes
	 */	
	public ArrayList<VisitedVertex<D>> visit(Graph<D> graph, Vertex<D> source) {
	//Inizializzazioni strutture globali
		time = 0;
		l = new ArrayList<VisitedVertex<D>>();
		visited = new HashMap<Vertex<D>, Boolean>();
		ArrayList<Vertex<D>> vert = graph.vertexes(); //Estrae vertici dal grafo
		for (int i=0; i<vert.size(); i++){
			 visited.put(vert.get(i), false); //Inizializza marcature
		} 
		for (int i=0; i<vert.size(); i++){
			if (!visited.get(vert.get(i)))
				DFSvisit(graph, new VisitedVertexDFS<D>(vert.get(i),null)); //u non ha padre
		}
		return l;
	}

	/**
	 * Auxiliary function used in the recursive implementation of the DFS visit
	 */
	private void DFSvisit(Graph<D> g, VisitedVertexDFS<D> v) {
		visited.put(v.getVertex(),true); //Setta marcatura del vertice visitato
		l.add(v); //Aggiunge il VisitedVertexDFS ricevuto a ArrayList da restituire
		//Setta discovery time
		time++;
		v.dt = time;
		Iterator<Edge<D>> it = g.outEdges(v.getVertex()).iterator();
		while(it.hasNext()) { //Controlla adiacenze
			Edge <D> e = it.next();
			Vertex<D> w = e.getDest();
			if (!visited.get(w)) //Se non ancora marcato visita il vert. adiacente
				DFSvisit(g, new VisitedVertexDFS<D>(w,v.getVertex()));
		}
		//Setta finish time
		time++;
		v.ft = time;


	}


		
}
