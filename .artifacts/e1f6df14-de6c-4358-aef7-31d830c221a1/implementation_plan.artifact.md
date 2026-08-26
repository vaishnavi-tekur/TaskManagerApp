# Implementation Plan - Fix WelcomeActivity and Task UI

This plan addresses the compiler error in `WelcomeActivity.kt`, implements the delete feature, fixes the UI alignment of "My Tasks", and adds colored priority labels.

## User Review Required

> [!NOTE]
> I will add a `CheckBox` to the task items to match the provided screenshot, even though it wasn't explicitly mentioned in the text instructions.

## Proposed Changes

### Android Resources

#### [MODIFY] [colors.xml](file:///D:/TaskManager/app/src/main/res/values/colors.xml)
- Add colors for priority levels: High (Red), Medium (Orange), Low (Green).

#### [MODIFY] [activity_welcome.xml](file:///D:/TaskManager/app/src/main/res/layout/activity_welcome.xml)
- Remove the constraint `android:layout_toStartOf="@id/tvTaskCount"` from the "My Tasks" header to keep it aligned to the left.

#### [MODIFY] [item_task.xml](file:///D:/TaskManager/app/src/main/res/layout/item_task.xml)
- Add a `CheckBox` on the left of the task content.
- Update layout constraints to accommodate the `CheckBox`.

---

### Task Components

#### [MODIFY] [TaskAdapter.kt](file:///D:/TaskManager/app/src/main/java/com/example/taskmanager/TaskAdapter.kt)
- Update `onBindViewHolder` to set the priority text color based on the priority level.
- Handle the `CheckBox` state (optional, for UI consistency).

#### [MODIFY] [WelcomeActivity.kt](file:///D:/TaskManager/app/src/main/java/com/example/taskmanager/WelcomeActivity.kt)
- Fix the `TaskAdapter` instantiation by providing the missing `onDeleteClick` lambda.
- Implement the logic to remove a task from the list and update the UI (adapter notification and task count update).

## Verification Plan

### Automated Tests
- No specific automated tests requested, but I will ensure the project compiles successfully.

### Manual Verification
- Deploy the app and verify:
    - "My Tasks" is aligned to the left.
    - Tasks are displayed with a checkbox on the left and a delete icon on the right.
    - Priority text color matches the priority level (High: Red, Medium: Orange).
    - Tapping the delete icon removes the task and updates the count header.
