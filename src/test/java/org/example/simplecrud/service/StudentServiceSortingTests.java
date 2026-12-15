package org.example.simplecrud.service;

import org.example.simplecrud.dao.StudentDao;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class StudentServiceSortingTests {

    @Test
    void acceptsExistingSortParametersAndEntityPropertyNames() {
        verifySort("stu_age", "stuAge", "asc", Sort.Direction.ASC);
        verifySort("stu_age", "stuAge", "desc", Sort.Direction.DESC);
        verifySort("stu_name", "stuName", "asc", Sort.Direction.ASC);
        verifySort("stu_id", "stuId", "desc", Sort.Direction.DESC);
        verifySort("stuAge", "stuAge", "asc", Sort.Direction.ASC);
        verifySort("id", "id", "asc", Sort.Direction.ASC);
        verifySort("is_active", "isActive", "asc", Sort.Direction.ASC);
        verifySort("local_date", "localDate", "asc", Sort.Direction.ASC);
    }

    private void verifySort(String sortBy, String property, String direction,
                            Sort.Direction expectedDirection) {
        StudentDao dao = mock(StudentDao.class);
        when(dao.findAll(any(Pageable.class))).thenReturn(Page.empty());
        StudentService service = new StudentService(dao);

        service.findAllStudents(0, 5, sortBy, direction);

        verify(dao).findAll(PageRequest.of(0, 5, Sort.by(expectedDirection, property)));
    }
}
