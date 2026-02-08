package com.example.demo.model;

public record Task(String id, String title, String description, boolean completed) {

    Task() {
        this(null, null, null, false);
    }

    public static TaskBuilderIdStep builder() {
        return new TaskBuilderImpl(null, null, null, false);
    }

    public static TaskBuilderTitleStep withId(String id) {
        return builder().id(id);
    }

    public static TaskBuilderDescriptionStep withTitle(String title) {
        return builder().id(null).title(title);
    }

    public static interface TaskBuilderIdStep {
        TaskBuilderTitleStep id(String id);
    }

    public static interface TaskBuilderTitleStep extends TaskBuilderIdStep {
        TaskBuilderDescriptionStep title(String title);
    }

    public static interface TaskBuilderDescriptionStep extends TaskBuilderTitleStep {
        TaskBuilderCompletedStep description(String description);
    }

    public static interface TaskBuilderCompletedStep extends TaskBuilderDescriptionStep {
        default TaskBuilderFinalStep completed() {
            return completed(true);
        }

        default TaskBuilderFinalStep nonCompleted() {
            return completed(false);
        }

        TaskBuilderFinalStep completed(boolean completed);

        default Task build() {
            return nonCompleted().build();
        }
    }

    public interface TaskBuilderFinalStep extends TaskBuilderCompletedStep {
        @Override
        Task build();
    }

    @SuppressWarnings("unused")
    record TaskBuilderImpl(String id, String title, String description, boolean isCompleted) implements
            TaskBuilderIdStep,
            TaskBuilderTitleStep,
            TaskBuilderDescriptionStep,
            TaskBuilderCompletedStep,
            TaskBuilderFinalStep {

        @Override
        public TaskBuilderTitleStep id(String id) {
            return new TaskBuilderImpl(id, this.title, this.description, this.isCompleted);
        }

        @Override
        public TaskBuilderDescriptionStep title(String title) {
            return new TaskBuilderImpl(this.id, title, this.description, this.isCompleted);
        }

        @Override
        public TaskBuilderCompletedStep description(String description) {
            return new TaskBuilderImpl(this.id, this.title, description, this.isCompleted);
        }

        @Override
        public TaskBuilderFinalStep completed(boolean completed) {
            return new TaskBuilderImpl(this.id, this.title, this.description, completed);
        }

        @Override
        public Task build() {
            return new Task(this.id, this.title, this.description, this.isCompleted);
        }
    }

}
