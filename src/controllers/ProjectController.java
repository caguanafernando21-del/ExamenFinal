package controllers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.ProjectMetrics;
import models.SoftwareProject;

public class ProjectController {

  public Set<SoftwareProject> FilterAndOrderProject(List<SoftwareProject> projects,
      double mininumWorkload) {

    Comparator<SoftwareProject> comparador = new Comparator<SoftwareProject>() {

      @Override
      public int compare(SoftwareProject s1, SoftwareProject s2) {

        if (s1.getProjectCode().equalsIgnoreCase(s2.getProjectCode())
            && s1.getMetrics().getWorkload() == s2.getMetrics().getWorkload()) {
          return 0;
        }

        if (s1.getMetrics().getWorkload() == s2.getMetrics().getWorkload()) {
          return s2.getProjectCode().compareToIgnoreCase(s1.getProjectCode());
        }
        return 0;
      }
    };
    TreeSet<SoftwareProject> resultado = new TreeSet<>(comparador);
    for (SoftwareProject pro : projects) {
      if (pro.getMetrics().getWorkload() >= mininumWorkload) {
        resultado.add(pro);
      }
    }
    return resultado;
  }

  public TreeMap<String, TreeSet<Integer>> classifyAnExtractProjects(List<SoftwareProject> projects,
      String requestedCategory) {

    TreeMap<String, TreeSet<Integer>> mapa = new TreeMap<>();
    mapa.put("CRITICAL", new TreeSet<>());
    mapa.put("STANDAR", new TreeSet<>());
    mapa.put("SMALL", new TreeSet<>());

    List<SoftwareProject> nuevo = new ArrayList<>();

    for (SoftwareProject nose : projects) {
      String[] partes = nose.getProjectCode().split("-");

      int codigo = Integer.parseInt(partes[1]);

      // Clasificación por rangos.
      if (nose.getMetrics().getWorkload() >= 900 ||
          nose.getMetrics().getPendingTask() >= 18) {

        mapa.get("critical").add(codigo);
      } else if (nose.getMetrics().getWorkload() >= 350) {
        mapa.get("Standar").add(codigo);
      } else {
        mapa.get("Small").add(codigo);
      }
    }
    return mapa;
  }
}
