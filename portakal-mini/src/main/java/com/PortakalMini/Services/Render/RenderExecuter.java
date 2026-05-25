package com.PortakalMini.Services.Render;

import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Window.GraphicsController;

import java.util.List;
import java.util.ArrayList;

public class RenderExecuter {
    private List<RenderJob> jobQueue;

    public RenderExecuter() {
        this.jobQueue = new ArrayList<RenderJob>();
    }

    public RenderExecuter(List<RenderJob> jobQueue) {
        this.jobQueue = jobQueue;
    }

    public void addJobs(List<RenderJob> jobs) {
        jobQueue.addAll(jobs);
    }

    public void addJob(RenderJob job) {
        jobQueue.add(job);
    }

    public void removeJob(RenderJob job) {
        jobQueue.remove(job);
    }
    
    public void renderAll(GraphicsController graphics, CameraComponent camera, int viewportWidth, int viewportHeight) {
        Camera2D camera2D = camera.getCamera2D();
        camera2D.setViewportSize(viewportWidth, viewportHeight);
        sortJobsByLayer();

        for (RenderJob job : jobQueue) {
            if (camera.candUrenderThis(job.getLayer())) {
                if (job.getColor() != null) {
                    graphics.setColor(job.getColor());
                }

                job.render(graphics, camera2D);
            }
        }
    }

    public void renderAll(GraphicsController graphics, int viewportWidth, int viewportHeight, double pixelsPerUnit) {
        Camera2D camera2D = new Camera2D(new Transform(), pixelsPerUnit);
        camera2D.setViewportSize(viewportWidth, viewportHeight);
        sortJobsByLayer();

        for (RenderJob job : jobQueue) {
            if (job.getColor() != null) {
                graphics.setColor(job.getColor());
            }

            job.render(graphics, camera2D);
        }
    }

    private void sortJobsByLayer() {
        jobQueue.sort((job1, job2) -> Integer.compare(job1.getLayer(), job2.getLayer()));
    }
}
