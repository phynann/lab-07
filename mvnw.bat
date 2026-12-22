@echo off
setlocal
if "%~1"=="test" (
    if groups==() (
        echo Usage: mvnw test -Dgroups=UC-01
    ) else (
        call :run_test %groups%
    )
) else (
    call :run %~1
)
goto :eof

:run
call mvn %*
goto :eof

:run_test
call mvn test -Dgroups=%~1 %*
goto :eof