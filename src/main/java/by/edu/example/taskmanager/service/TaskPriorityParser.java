package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Разбирает текстовое значение приоритета задачи.
 * Некорректное значение не подменяется значением по умолчанию, а превращается
 * в доменное исключение с сохранением исходной причины.
 */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строковый приоритет в элемент перечисления без учёта регистра.
     *
     * @param rawValue исходное значение параметра запроса; null означает отсутствие фильтра
     * @return разобранный приоритет или null, если параметр не задан
     * @throws InvalidTaskPriorityException если значение не соответствует перечислению
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
